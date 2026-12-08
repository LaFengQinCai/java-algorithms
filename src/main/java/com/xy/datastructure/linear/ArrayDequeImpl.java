package com.xy.datastructure.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * 手写双端队列（环形数组实现）。
 *
 * <p>用一块固定数组 + 一个「队首下标」{@code head} 表示逻辑队列：第 i 个元素存在
 * {@code data[(head + i) % data.length]}。数组首尾逻辑上是相连的，所以从两端进出都
 * 不用搬移元素，全部 O(1)。
 *
 * <p>关键技巧是环形取模要用 {@link Math#floorMod}：{@code head - 1} 可能变成 -1，
 * 而 Java 的 {@code %} 对负数返回负值，直接算下标会越界。
 *
 * <p>JDK 对照：{@code java.util.ArrayDeque} 用的就是这个结构，它同时能当栈和队列用，
 * 是 {@code Stack} 与 {@code LinkedList} 的推荐替代品。
 *
 * <p>操作复杂度：两端进出均摊 O(1)，按下标访问 O(1)。
 */
public class ArrayDequeImpl implements Iterable<Integer> {

    private static final int DEFAULT_CAPACITY = 8;

    private int[] data;

    /** 逻辑队首在数组中的物理下标。 */
    private int head;

    private int size;

    /** 创建默认容量（8）的双端队列。 */
    public ArrayDequeImpl() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * 按指定初始容量创建。
     *
     * @param initialCapacity 初始容量，不能为负；为 0 时按 1 处理
     * @throws IllegalArgumentException 容量为负时抛出
     */
    public ArrayDequeImpl(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("初始容量不能为负数: " + initialCapacity);
        }
        this.data = new int[Math.max(initialCapacity, 1)];
    }

    /**
     * 元素个数。
     *
     * @return 队列中元素数量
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
     * 头部插入。
     *
     * @param value 待插入的值
     */
    public void addFirst(int value) {
        ensureCapacity(size + 1);
        head = Math.floorMod(head - 1, data.length);
        data[head] = value;
        size++;
    }

    /**
     * 尾部追加。
     *
     * @param value 待追加的值
     */
    public void addLast(int value) {
        ensureCapacity(size + 1);
        data[Math.floorMod(head + size, data.length)] = value;
        size++;
    }

    /**
     * 删除头部元素。
     *
     * @return 被删除的值
     * @throws NoSuchElementException 队列为空时抛出
     */
    public int removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("双端队列为空");
        }
        int value = data[head];
        head = Math.floorMod(head + 1, data.length);
        size--;
        return value;
    }

    /**
     * 删除尾部元素。
     *
     * @return 被删除的值
     * @throws NoSuchElementException 队列为空时抛出
     */
    public int removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("双端队列为空");
        }
        int value = data[Math.floorMod(head + size - 1, data.length)];
        size--;
        return value;
    }

    /**
     * 查看头部元素但不删除。
     *
     * @return 头部元素
     * @throws NoSuchElementException 队列为空时抛出
     */
    public int peekFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("双端队列为空");
        }
        return data[head];
    }

    /**
     * 查看尾部元素但不删除。
     *
     * @return 尾部元素
     * @throws NoSuchElementException 队列为空时抛出
     */
    public int peekLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("双端队列为空");
        }
        return data[Math.floorMod(head + size - 1, data.length)];
    }

    /**
     * 按下标访问，0 表示队首。
     *
     * @param index 下标，取值范围 {@code [0, size)}
     * @return 该位置的元素
     * @throws IndexOutOfBoundsException 下标越界时抛出
     */
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
        return data[Math.floorMod(head + index, data.length)];
    }

    /** 清空队列。 */
    public void clear() {
        head = 0;
        size = 0;
    }

    /**
     * 导出为数组，顺序为队首到队尾。
     *
     * @return 队首在前的元素数组
     */
    public int[] toArray() {
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = data[Math.floorMod(head + i, data.length)];
        }
        return result;
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= data.length) {
            return;
        }
        int newCapacity = data.length + (data.length >> 1) + 1;
        if (newCapacity < minCapacity) {
            newCapacity = minCapacity;
        }
        int[] newData = new int[newCapacity];
        for (int i = 0; i < size; i++) {
            newData[i] = data[Math.floorMod(head + i, data.length)];
        }
        data = newData;
        head = 0;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                builder.append(", ");
            }
            builder.append(data[Math.floorMod(head + i, data.length)]);
        }
        return builder.append(']').toString();
    }

    /**
     * 迭代顺序为队首到队尾。
     *
     * @return 迭代器
     */
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {

            private int index;

            @Override
            public boolean hasNext() {
                return index < size;
            }

            @Override
            public Integer next() {
                if (index >= size) {
                    throw new NoSuchElementException();
                }
                return data[Math.floorMod(head + index++, data.length)];
            }
        };
    }
}
