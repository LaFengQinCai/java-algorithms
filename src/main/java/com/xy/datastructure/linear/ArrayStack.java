package com.xy.datastructure.linear;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * 手写顺序栈（数组实现）。
 *
 * <p>后进先出（LIFO）。{@code size} 始终等于「栈顶元素的下标 + 1」，也就是下一个空位。
 * 所有操作只在一端进行，因此没有搬移元素的开销。
 *
 * <p>JDK 对照：{@code java.util.ArrayDeque} 才是推荐的栈实现。
 * {@code java.util.Stack} 是遗留类（继承 {@code Vector}，方法带同步锁，性能差），不要用。
 *
 * <p>操作复杂度：{@code push}/{@code pop}/{@code peek} 均摊 O(1)，扩容时单次 O(n)。
 */
public class ArrayStack implements Iterable<Integer> {

    private static final int DEFAULT_CAPACITY = 10;

    private int[] data;

    /** 元素个数，同时是下一个可写入位置的下标。 */
    private int size;

    /** 创建默认容量（10）的栈。 */
    public ArrayStack() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * 按指定初始容量创建。
     *
     * @param initialCapacity 初始容量，不能为负
     * @throws IllegalArgumentException 容量为负时抛出
     */
    public ArrayStack(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("初始容量不能为负数: " + initialCapacity);
        }
        this.data = new int[initialCapacity];
    }

    /**
     * 元素个数。
     *
     * @return 栈中元素数量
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
     * 入栈。
     *
     * @param value 待压入的值
     */
    public void push(int value) {
        ensureCapacity(size + 1);
        data[size++] = value;
    }

    /**
     * 出栈。
     *
     * @return 栈顶元素
     * @throws NoSuchElementException 栈为空时抛出
     */
    public int pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("栈为空");
        }
        return data[--size];
    }

    /**
     * 查看栈顶但不弹出。
     *
     * @return 栈顶元素
     * @throws NoSuchElementException 栈为空时抛出
     */
    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("栈为空");
        }
        return data[size - 1];
    }

    /** 清空栈，容量不变。 */
    public void clear() {
        size = 0;
    }

    /**
     * 导出为数组，顺序为栈底到栈顶。
     *
     * @return 栈底在前的元素数组
     */
    public int[] toArray() {
        return Arrays.copyOf(data, size);
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= data.length) {
            return;
        }
        int newCapacity = data.length + (data.length >> 1) + 1;
        if (newCapacity < minCapacity) {
            newCapacity = minCapacity;
        }
        data = Arrays.copyOf(data, newCapacity);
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
        return builder.append("] <- 栈顶在右侧").toString();
    }

    /**
     * 迭代顺序为栈底到栈顶，与 {@link #toArray()} 一致。
     *
     * @return 迭代器
     */
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {

            private int cursor;

            @Override
            public boolean hasNext() {
                return cursor < size;
            }

            @Override
            public Integer next() {
                if (cursor >= size) {
                    throw new NoSuchElementException();
                }
                return data[cursor++];
            }
        };
    }
}
