package com.xy.datastructure.hash;

import java.util.Objects;

/**
 * 手写哈希表（开放寻址法 / 线性探测 + 墓碑标记）。
 *
 * <p>与 {@link ChainedHashMap} 的对比：链地址法用链表存冲突元素，是不连续的内存；
 * 开放寻址法把冲突元素放进数组的「下一个空位」，全部数据挤在连续内存里，
 * 缓存命中率更高，代价是删除变麻烦。
 *
 * <p><b>为什么删除要留墓碑</b>：查找时一旦遇到空位就停止探测。如果直接把删除位置置空，
 * 排在它后面的同哈希元素就再也探不到了（探测链断了）。所以删除只能标记为「墓碑」，
 * 让探测继续往下走，插入时再优先复用墓碑。
 *
 * <p>三块并行的数组分别存键、值和槽状态：{@code EMPTY}（从未使用）、
 * {@code USED}（占用）、{@code DELETED}（墓碑）。用 {@code Object[]} 存键值是因为
 * Java 不能创建泛型数组（类型擦除），取值时再做强制转换。
 *
 * <p>操作复杂度：平均 O(1)；当墓碑比例过高、连续冲突变多时会退化。
 *
 * @param <K> 键类型
 * @param <V> 值类型
 */
public class OpenAddressingHashMap<K, V> {

    private static final int DEFAULT_CAPACITY = 16;

    private static final float LOAD_FACTOR = 0.7f;

    private static final byte EMPTY = 0;

    private static final byte USED = 1;

    private static final byte DELETED = 2;

    private Object[] keys;

    private Object[] values;

    private byte[] slots;

    /** 存活键值对数量。 */
    private int size;

    /** 墓碑数量，用于判断何时清理。 */
    private int deletedCount;

    /** 创建默认容量（16）的哈希表。 */
    public OpenAddressingHashMap() {
        this.keys = new Object[DEFAULT_CAPACITY];
        this.values = new Object[DEFAULT_CAPACITY];
        this.slots = new byte[DEFAULT_CAPACITY];
    }

    /**
     * 键值对数量。
     *
     * @return 存活元素个数（不含墓碑）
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
     * 当前槽数组长度。
     *
     * @return 容量
     */
    public int capacity() {
        return keys.length;
    }

    /**
     * 墓碑数量，用于观察删除带来的副作用。
     *
     * @return 墓碑个数
     */
    public int deletedCount() {
        return deletedCount;
    }

    /**
     * 存入键值对；键已存在则覆盖值。
     *
     * @param key   键，不允许为 {@code null}
     * @param value 值
     * @return 被覆盖的旧值；新插入时返回 {@code null}
     * @throws NullPointerException 键为 {@code null} 时抛出（开放寻址法无法用 {@code null} 参与探测）
     */
    public V put(K key, V value) {
        Objects.requireNonNull(key, "开放寻址法不支持 null 键");
        int slot = findSlot(key);
        if (slots[slot] == USED) {
            V old = valueAt(slot);
            values[slot] = value;
            return old;
        }
        if (slots[slot] == DELETED) {
            deletedCount--;
        }
        keys[slot] = key;
        values[slot] = value;
        slots[slot] = USED;
        size++;
        if ((size + deletedCount) >= keys.length * LOAD_FACTOR) {
            rehash(keys.length << 1);
        }
        return null;
    }

    /**
     * 按键取值。
     *
     * @param key 键
     * @return 对应的值；不存在返回 {@code null}
     */
    public V get(K key) {
        if (key == null) {
            return null;
        }
        int length = keys.length;
        int slot = hash(key) & (length - 1);
        while (slots[slot] != EMPTY) {
            if (slots[slot] == USED && Objects.equals(keys[slot], key)) {
                return valueAt(slot);
            }
            slot = (slot + 1) & (length - 1);
        }
        return null;
    }

    /**
     * 是否包含某个键。
     *
     * @param key 键
     * @return 存在返回 {@code true}
     */
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    /**
     * 删除键值对，并把槽标记为墓碑。
     *
     * @param key 键
     * @return 被删除的值；不存在返回 {@code null}
     */
    public V remove(K key) {
        if (key == null) {
            return null;
        }
        int length = keys.length;
        int slot = hash(key) & (length - 1);
        while (slots[slot] != EMPTY) {
            if (slots[slot] == USED && Objects.equals(keys[slot], key)) {
                V old = valueAt(slot);
                keys[slot] = null;
                values[slot] = null;
                slots[slot] = DELETED;
                size--;
                deletedCount++;
                return old;
            }
            slot = (slot + 1) & (length - 1);
        }
        return null;
    }

    /** 清空所有槽，包括墓碑。 */
    public void clear() {
        java.util.Arrays.fill(keys, null);
        java.util.Arrays.fill(values, null);
        java.util.Arrays.fill(slots, EMPTY);
        size = 0;
        deletedCount = 0;
    }

    /**
     * 探测键应落在哪个槽。
     *
     * @param key 非空键
     * @return 命中时返回已占用的槽下标；未命中时返回可插入的槽（优先复用第一个墓碑）
     */
    private int findSlot(K key) {
        int length = keys.length;
        int slot = hash(key) & (length - 1);
        int firstDeleted = -1;
        while (slots[slot] != EMPTY) {
            if (slots[slot] == USED) {
                if (Objects.equals(keys[slot], key)) {
                    return slot;
                }
            } else if (firstDeleted < 0) {
                firstDeleted = slot;
            }
            slot = (slot + 1) & (length - 1);
        }
        return firstDeleted >= 0 ? firstDeleted : slot;
    }

    /** 重建整个表，顺带清掉墓碑。 */
    private void rehash(int newCapacity) {
        Object[] oldKeys = keys;
        Object[] oldValues = values;
        byte[] oldSlots = slots;

        keys = new Object[newCapacity];
        values = new Object[newCapacity];
        slots = new byte[newCapacity];
        int oldSize = size;
        size = 0;
        deletedCount = 0;

        for (int i = 0; i < oldKeys.length; i++) {
            if (oldSlots[i] == USED) {
                @SuppressWarnings("unchecked")
                K key = (K) oldKeys[i];
                @SuppressWarnings("unchecked")
                V value = (V) oldValues[i];
                insertWithoutCheck(key, value);
            }
        }
        if (size != oldSize) {
            throw new IllegalStateException("rehash 后元素数量不一致");
        }
    }

    private void insertWithoutCheck(K key, V value) {
        int length = keys.length;
        int slot = hash(key) & (length - 1);
        while (slots[slot] != EMPTY) {
            slot = (slot + 1) & (length - 1);
        }
        keys[slot] = key;
        values[slot] = value;
        slots[slot] = USED;
        size++;
    }

    @SuppressWarnings("unchecked")
    private V valueAt(int slot) {
        return (V) values[slot];
    }

    /** 哈希扰动：把高位混入低位。 */
    private static int hash(Object key) {
        int h = key.hashCode();
        return h ^ (h >>> 16);
    }
}
