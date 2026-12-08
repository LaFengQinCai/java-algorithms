package com.xy.datastructure.hash;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 手写 LRU 缓存（最近最少使用淘汰）。
 *
 * <p>需要同时满足两件事：按 key 查询 O(1)（用哈希表），按使用顺序淘汰 O(1)（用双向链表）。
 * 所以结构是「哈希表 + 双向链表」的组合：哈希表存 key 到链表节点的映射，
 * 链表头是最久未使用、链表尾是最近使用。
 *
 * <p>访问或写入一个 key 时把对应节点移动到链表尾部；容量满时摘掉链表头节点并同步从哈希表删除。
 *
 * <p>JDK 对照：{@code new LinkedHashMap<>(capacity, 0.75f, true)} 并把
 * {@code removeEldestEntry} 返回 {@code true} 就能直接实现 LRU——它内部正是这个结构。
 * 本类手写一遍是为了看清它到底怎么回事。
 *
 * <p>操作复杂度：{@code get}/{@code put} 都是 O(1)。
 *
 * @param <K> 键类型
 * @param <V> 值类型
 */
public class LruCache<K, V> {

    private static final class Node<K, V> {

        K key;

        V value;

        Node<K, V> prev;

        Node<K, V> next;
    }

    private final int capacity;

    /** key 到链表节点的索引，这是 O(1) 定位的关键。 */
    private final Map<K, Node<K, V>> index = new HashMap<>();

    /** 头部哨兵：{@code head.next} 是最久未使用的节点。 */
    private final Node<K, V> head = new Node<>();

    /** 尾部哨兵：{@code tail.prev} 是最近使用的节点。 */
    private final Node<K, V> tail = new Node<>();

    /**
     * 创建缓存。
     *
     * @param capacity 最大容量，必须为正数
     * @throws IllegalArgumentException 容量非正时抛出
     */
    public LruCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("容量必须为正数: " + capacity);
        }
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    /**
     * 读取并标记为最近使用。
     *
     * @param key 键
     * @return 对应的值；不存在返回 {@code null}
     */
    public V get(K key) {
        Node<K, V> node = index.get(key);
        if (node == null) {
            return null;
        }
        moveToTail(node);
        return node.value;
    }

    /**
     * 写入并标记为最近使用；容量超限时淘汰最久未使用的键。
     *
     * @param key   键
     * @param value 值
     */
    public void put(K key, V value) {
        Node<K, V> node = index.get(key);
        if (node != null) {
            node.value = value;
            moveToTail(node);
            return;
        }
        node = new Node<>();
        node.key = key;
        node.value = value;
        index.put(key, node);
        appendToTail(node);
        if (index.size() > capacity) {
            Node<K, V> eldest = head.next;
            unlink(eldest);
            index.remove(eldest.key);
        }
    }

    /**
     * 当前缓存数量。
     *
     * @return 元素个数
     */
    public int size() {
        return index.size();
    }

    /**
     * 是否包含某个键（不计入使用顺序）。
     *
     * @param key 键
     * @return 存在返回 {@code true}
     */
    public boolean containsKey(K key) {
        return index.containsKey(key);
    }

    /**
     * 最大容量。
     *
     * @return 容量
     */
    public int capacity() {
        return capacity;
    }

    /**
     * 按最近使用到最久未使用导出所有键，用于验证淘汰顺序。
     *
     * @return 键列表，第一个是最近使用
     */
    public List<K> keysByRecentUse() {
        List<K> result = new ArrayList<>(index.size());
        for (Node<K, V> node = tail.prev; node != head; node = node.prev) {
            result.add(node.key);
        }
        return result;
    }

    private void moveToTail(Node<K, V> node) {
        unlink(node);
        appendToTail(node);
    }

    private void appendToTail(Node<K, V> node) {
        node.prev = tail.prev;
        node.next = tail;
        tail.prev.next = node;
        tail.prev = node;
    }

    private void unlink(Node<K, V> node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.prev = null;
        node.next = null;
    }
}
