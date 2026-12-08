package com.xy.datastructure.hash;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * 手写哈希表（链地址法 / separate chaining）。
 *
 * <p>结构：一个 {@code Node[]} 数组作为桶，每个桶挂一条单向链表。所有哈希值相同的键
 * 落在同一个桶里，查找时先定位桶再顺着链比较。实现方式与 {@code java.util.HashMap} 的
 * Java 8 版本一致（JDK 在链长超过 8 时会转成红黑树，本类没有这一步）。
 *
 * <p>三个关键设计：
 * <ul>
 *   <li><b>容量取 2 的幂</b>，于是取模可以写成 {@code hash & (capacity - 1)}，
 *       比 {@code %} 快，且扩容时下标只取决于哈希的某一位。</li>
 *   <li><b>哈希扰动</b>：{@code h ^ (h >>> 16)} 把高 16 位混到低位。
 *       因为下标只用低位，不扰动的话高位信息全被丢弃，冲突会明显变多。</li>
 *   <li><b>负载因子 0.75</b>：元素数超过 {@code 容量 × 0.75} 就翻倍扩容并重新分配所有节点。</li>
 * </ul>
 *
 * <p>操作复杂度：{@code put}/{@code get}/{@code remove} 平均 O(1)，
 * 最坏 O(n)（所有键都落在一个桶里）。
 *
 * @param <K> 键类型
 * @param <V> 值类型
 */
public class ChainedHashMap<K, V> {

    private static final int DEFAULT_CAPACITY = 16;

    private static final float LOAD_FACTOR = 0.75f;

    private static final class Node<K, V> {

        /** 缓存的哈希值，避免重复调用 {@code hashCode}。 */
        final int hash;

        final K key;

        V value;

        Node<K, V> next;

        Node(int hash, K key, V value, Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node<K, V>[] table;

    private int size;

    /** 触发扩容的元素数阈值。 */
    private int threshold;

    /**
     * 创建默认容量（16）的哈希表。
     */
    @SuppressWarnings("unchecked")
    public ChainedHashMap() {
        this.table = (Node<K, V>[]) new Node[DEFAULT_CAPACITY];
        this.threshold = (int) (DEFAULT_CAPACITY * LOAD_FACTOR);
    }

    /**
     * 键值对数量。
     *
     * @return 元素个数
     */
    public int size() {
        return size;
    }

    /**
     * 是否为空。
     *
     * @return 无元素时为 {@code true}
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * 当前桶数组长度，用于观察扩容。
     *
     * @return 容量
     */
    public int capacity() {
        return table.length;
    }

    /**
     * 存入键值对；键已存在则覆盖值。
     *
     * @param key   键，允许为 {@code null}
     * @param value 值，允许为 {@code null}
     * @return 被覆盖的旧值；新插入时返回 {@code null}
     */
    public V put(K key, V value) {
        int hash = hash(key);
        int index = indexFor(hash, table.length);
        for (Node<K, V> node = table[index]; node != null; node = node.next) {
            if (node.hash == hash && Objects.equals(node.key, key)) {
                V old = node.value;
                node.value = value;
                return old;
            }
        }
        table[index] = new Node<>(hash, key, value, table[index]);
        if (++size > threshold) {
            resize();
        }
        return null;
    }

    /**
     * 按键取值。
     *
     * @param key 键，允许为 {@code null}
     * @return 对应的值；键不存在返回 {@code null}
     */
    public V get(K key) {
        int hash = hash(key);
        int index = indexFor(hash, table.length);
        for (Node<K, V> node = table[index]; node != null; node = node.next) {
            if (node.hash == hash && Objects.equals(node.key, key)) {
                return node.value;
            }
        }
        return null;
    }

    /**
     * 按键取值，键不存在时返回默认值。
     *
     * @param key          键
     * @param defaultValue 键不存在时的返回值
     * @return 值或默认值
     */
    public V getOrDefault(K key, V defaultValue) {
        V value = get(key);
        return value != null ? value : defaultValue;
    }

    /**
     * 是否包含某个键。
     *
     * @param key 键
     * @return 存在返回 {@code true}
     */
    public boolean containsKey(K key) {
        int hash = hash(key);
        int index = indexFor(hash, table.length);
        for (Node<K, V> node = table[index]; node != null; node = node.next) {
            if (node.hash == hash && Objects.equals(node.key, key)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 删除键值对。
     *
     * @param key 键
     * @return 被删除的值；键不存在返回 {@code null}
     */
    public V remove(K key) {
        int hash = hash(key);
        int index = indexFor(hash, table.length);
        Node<K, V> prev = null;
        for (Node<K, V> node = table[index]; node != null; node = node.next) {
            if (node.hash == hash && Objects.equals(node.key, key)) {
                if (prev == null) {
                    table[index] = node.next;
                } else {
                    prev.next = node.next;
                }
                size--;
                return node.value;
            }
            prev = node;
        }
        return null;
    }

    /** 清空所有键值对，容量保持不变。 */
    public void clear() {
        Arrays.fill(table, null);
        size = 0;
    }

    /**
     * 导出所有键，顺序不保证。
     *
     * @return 键的列表
     */
    public List<K> keys() {
        List<K> result = new ArrayList<>(size);
        for (Node<K, V> head : table) {
            for (Node<K, V> node = head; node != null; node = node.next) {
                result.add(node.key);
            }
        }
        return result;
    }

    /**
     * 查看第 index 个桶里挂了几个节点，用于观察冲突分布。
     *
     * @param index 桶下标
     * @return 该桶的链长
     */
    public int bucketSize(int index) {
        int count = 0;
        for (Node<K, V> node = table[index]; node != null; node = node.next) {
            count++;
        }
        return count;
    }

    /** 容量翻倍并把所有节点重新分配到新桶里。 */
    @SuppressWarnings("unchecked")
    private void resize() {
        Node<K, V>[] oldTable = table;
        int newCapacity = oldTable.length << 1;
        table = (Node<K, V>[]) new Node[newCapacity];
        threshold = (int) (newCapacity * LOAD_FACTOR);
        for (Node<K, V> head : oldTable) {
            for (Node<K, V> node = head; node != null; ) {
                Node<K, V> next = node.next;
                int index = indexFor(node.hash, newCapacity);
                node.next = table[index];
                table[index] = node;
                node = next;
            }
        }
    }

    /** 哈希扰动：把高 16 位混入低位，减少只用低位造成的冲突。 */
    private static int hash(Object key) {
        int h = key == null ? 0 : key.hashCode();
        return h ^ (h >>> 16);
    }

    /** 容量是 2 的幂，取模等价于按位与。 */
    private static int indexFor(int hash, int capacity) {
        return hash & (capacity - 1);
    }
}
