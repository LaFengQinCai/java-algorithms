package com.xy.datastructure.linear;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * 手写动态数组。
 *
 * <p><b>C++ 对应</b>：{@code std::vector<int>}
 * <b>Java 对应</b>：{@code java.util.ArrayList<Integer>}
 *
 * <p>为什么手写 {@code int} 版本而不是直接用 {@code ArrayList<Integer>}：
 * Java 泛型不支持基本类型，{@code ArrayList<Integer>} 每次 add/get 都要装箱拆箱，
 * 而 C++ 的 {@code vector<int>} 是模板特化、零开销。算法题里对性能敏感的数组用 {@code int[]}
 * 或本类，不要用 {@code List<Integer>}。
 *
 * <p>操作复杂度：
 * <ul>
 *   <li>尾部追加 {@code add(value)} —— 均摊 O(1)（扩容时 O(n)）</li>
 *   <li>按下标读/写 {@code get}/{@code set} —— O(1)</li>
 *   <li>中间插入/删除 —— O(n)，需要搬移元素</li>
 *   <li>按值查找 {@code indexOf} —— O(n)</li>
 * </ul>
 *
 * <p>扩容策略采用 1.5 倍增长（与 JDK ArrayList 一致）。相比 2 倍增长，1.5 倍更省内存、
 * 且能复用被释放的旧块；代价是拷贝次数略多。
 */
public class IntArrayList implements Iterable<Integer> {

    private static final int DEFAULT_CAPACITY = 10;

    /** 实际存储，长度即当前容量，{@code data.length >= size} 恒成立。 */
    private int[] data;

    /** 元素个数，永远指向「下一个空位」。 */
    private int size;

    /** 结构修改计数，供迭代器做 fail-fast 检查。 */
    private int modCount;

    /** 创建默认容量（10）的动态数组。 */
    public IntArrayList() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * 按指定初始容量创建。
     *
     * @param initialCapacity 初始容量，不能为负
     * @throws IllegalArgumentException 容量为负时抛出
     */
    public IntArrayList(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("初始容量不能为负数: " + initialCapacity);
        }
        this.data = new int[initialCapacity];
    }

    /**
     * 元素个数。
     *
     * @return 当前元素个数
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
     * 尾部追加。
     *
     * @param value 待追加的值
     */
    public void add(int value) {
        ensureCapacity(size + 1);
        data[size++] = value;
        modCount++;
    }

    /**
     * 在指定位置插入，其后元素整体右移一位。
     *
     * @param index 插入位置，取值范围 {@code [0, size]}
     * @param value 待插入的值
     * @throws IndexOutOfBoundsException 下标越界时抛出
     */
    public void add(int index, int value) {
        checkPositionIndex(index);
        ensureCapacity(size + 1);
        System.arraycopy(data, index, data, index + 1, size - index);
        data[index] = value;
        size++;
        modCount++;
    }

    /**
     * 读取指定位置的元素。
     *
     * @param index 下标，取值范围 {@code [0, size)}
     * @return 该位置的元素
     * @throws IndexOutOfBoundsException 下标越界时抛出
     */
    public int get(int index) {
        checkElementIndex(index);
        return data[index];
    }

    /**
     * 修改指定位置的元素。
     *
     * @param index 下标，取值范围 {@code [0, size)}
     * @param value 新值
     * @return 被替换掉的旧值
     * @throws IndexOutOfBoundsException 下标越界时抛出
     */
    public int set(int index, int value) {
        checkElementIndex(index);
        int old = data[index];
        data[index] = value;
        return old;
    }

    /**
     * 删除指定位置元素，其后元素整体左移一位。
     *
     * @param index 下标，取值范围 {@code [0, size)}
     * @return 被删除的元素
     * @throws IndexOutOfBoundsException 下标越界时抛出
     */
    public int removeAt(int index) {
        checkElementIndex(index);
        int old = data[index];
        int moved = size - index - 1;
        if (moved > 0) {
            System.arraycopy(data, index + 1, data, index, moved);
        }
        data[--size] = 0;
        modCount++;
        return old;
    }

    /**
     * 删除第一个等于给定值的元素。
     *
     * @param value 待删除的值
     * @return 删除成功返回 {@code true}，未找到返回 {@code false}
     */
    public boolean removeValue(int value) {
        int index = indexOf(value);
        if (index < 0) {
            return false;
        }
        removeAt(index);
        return true;
    }

    /**
     * 查找值首次出现的下标。
     *
     * @param value 待查找的值
     * @return 下标；不存在返回 -1
     */
    public int indexOf(int value) {
        for (int i = 0; i < size; i++) {
            if (data[i] == value) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 是否包含某个值。
     *
     * @param value 待查找的值
     * @return 存在返回 {@code true}
     */
    public boolean contains(int value) {
        return indexOf(value) >= 0;
    }

    /** 清空所有元素，容量保持不变。 */
    public void clear() {
        Arrays.fill(data, 0, size, 0);
        size = 0;
        modCount++;
    }

    /**
     * 导出为定长数组（副本，后续修改不影响本实例）。
     *
     * @return 元素按顺序组成的数组
     */
    public int[] toArray() {
        return Arrays.copyOf(data, size);
    }

    /**
     * 确保容量至少为 {@code minCapacity}，不够则扩容。
     *
     * @param minCapacity 期望的最小容量
     */
    public void ensureCapacity(int minCapacity) {
        if (minCapacity <= data.length) {
            return;
        }
        int oldCapacity = data.length;
        int newCapacity = oldCapacity + (oldCapacity >> 1) + 1;
        if (newCapacity < minCapacity) {
            newCapacity = minCapacity;
        }
        if (newCapacity < 0) {
            throw new OutOfMemoryError("容量溢出: " + minCapacity);
        }
        data = Arrays.copyOf(data, newCapacity);
    }

    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
    }

    private void checkPositionIndex(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                builder.append(", ");
            }
            builder.append(data[i]);
        }
        return builder.append(']').toString();
    }

    /**
     * 支持 for-each 的迭代器，遵循 JDK 的 fail-fast 约定：
     * 遍历过程中若结构被修改，下一次 {@code hasNext}/{@code next} 抛
     * {@link ConcurrentModificationException}。
     *
     * @return 迭代器
     */
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {

            private int cursor;

            private final int expectedModCount = modCount;

            @Override
            public boolean hasNext() {
                checkForComodification();
                return cursor < size;
            }

            @Override
            public Integer next() {
                checkForComodification();
                if (cursor >= size) {
                    throw new NoSuchElementException();
                }
                return data[cursor++];
            }

            private void checkForComodification() {
                if (expectedModCount != modCount) {
                    throw new ConcurrentModificationException();
                }
            }
        };
    }
}
