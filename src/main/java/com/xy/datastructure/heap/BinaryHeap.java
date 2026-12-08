package com.xy.datastructure.heap;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * 手写二叉堆（可配置小顶堆 / 大顶堆）。
 *
 * <p>用数组存完全二叉树，不需要指针：下标 {@code i} 的左右孩子是 {@code 2i+1}、{@code 2i+2}，
 * 父亲是 {@code (i-1)/2}。堆只维护「父子有序」这一条弱不变量：小顶堆里任意父亲都小于等于孩子，
 * 因此根永远是全局最小值，但数组整体并不是有序的。
 *
 * <p>两个核心操作：
 * <ul>
 *   <li><b>上浮 siftUp</b>：新元素放末尾，与父亲比较并逐层上移。</li>
 *   <li><b>下沉 siftDown</b>：把末尾元素搬到根，与较小的孩子交换并逐层下移。</li>
 * </ul>
 *
 * <p><b>建堆为什么是 O(n)</b>：从最后一个非叶子节点倒着做下沉，越靠下层的节点越多但下沉距离越短，
 * 求和后是 O(n)；逐个 push 建堆是 O(n log n)，慢一个量级。
 *
 * <p>操作复杂度：{@code push}/{@code pop} O(log n)，{@code peek} O(1)，
 * 批量建堆 O(n)，取走全部元素 O(n log n)。
 */
public class BinaryHeap {

    private static final int DEFAULT_CAPACITY = 10;

    /** 为 {@code true} 时是大顶堆，否则小顶堆。 */
    private final boolean maxHeap;

    private int[] data;

    private int size;

    /** 创建空的小顶堆。 */
    public BinaryHeap() {
        this(false);
    }

    /**
     * 创建空堆。
     *
     * @param maxHeap {@code true} 做大顶堆，{@code false} 做小顶堆
     */
    public BinaryHeap(boolean maxHeap) {
        this.maxHeap = maxHeap;
        this.data = new int[DEFAULT_CAPACITY];
    }

    /**
     * 用已有数组原地建堆，O(n)。
     *
     * @param values  待建堆的数组（不会被修改）
     * @param maxHeap {@code true} 做大顶堆，{@code false} 做小顶堆
     */
    public BinaryHeap(int[] values, boolean maxHeap) {
        this.maxHeap = maxHeap;
        this.data = Arrays.copyOf(values, Math.max(values.length, 1));
        this.size = values.length;
        for (int i = (size >>> 1) - 1; i >= 0; i--) {
            siftDown(i);
        }
    }

    /**
     * 是否为大顶堆。
     *
     * @return 大顶堆返回 {@code true}
     */
    public boolean isMaxHeap() {
        return maxHeap;
    }

    /**
     * 元素个数。
     *
     * @return 堆中元素数量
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
     * 压入元素。
     *
     * @param value 待插入的值
     */
    public void push(int value) {
        ensureCapacity(size + 1);
        data[size] = value;
        siftUp(size);
        size++;
    }

    /**
     * 批量压入。
     *
     * @param values 待插入的数组
     */
    public void pushAll(int[] values) {
        for (int value : values) {
            push(value);
        }
    }

    /**
     * 弹出堆顶。
     *
     * @return 小顶堆的最小值 / 大顶堆的最大值
     * @throws NoSuchElementException 堆为空时抛出
     */
    public int pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("堆为空");
        }
        int top = data[0];
        data[0] = data[--size];
        siftDown(0);
        return top;
    }

    /**
     * 查看堆顶但不弹出。
     *
     * @return 堆顶元素
     * @throws NoSuchElementException 堆为空时抛出
     */
    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("堆为空");
        }
        return data[0];
    }

    /**
     * 依次弹空堆，返回出堆顺序（堆会被清空）。
     *
     * @return 按优先级取出的数组
     */
    public int[] drain() {
        int[] result = new int[size];
        int index = 0;
        while (!isEmpty()) {
            result[index++] = pop();
        }
        return result;
    }

    /**
     * 导出内部数组顺序（层序，不是有序序列），用于观察堆结构。
     *
     * @return 前 {@code size} 个元素
     */
    public int[] toLevelOrderArray() {
        return Arrays.copyOf(data, size);
    }

    /** 清空堆，容量不变。 */
    public void clear() {
        size = 0;
    }

    private void siftUp(int index) {
        int value = data[index];
        while (index > 0) {
            int parent = (index - 1) >>> 1;
            if (!higher(value, data[parent])) {
                break;
            }
            data[index] = data[parent];
            index = parent;
        }
        data[index] = value;
    }

    private void siftDown(int index) {
        int value = data[index];
        int half = size >>> 1;
        while (index < half) {
            int child = (index << 1) + 1;
            int right = child + 1;
            if (right < size && higher(data[right], data[child])) {
                child = right;
            }
            if (!higher(data[child], value)) {
                break;
            }
            data[index] = data[child];
            index = child;
        }
        data[index] = value;
    }

    /** 判断 a 是否应该排在 b 更靠近堆顶。 */
    private boolean higher(int a, int b) {
        return maxHeap ? a > b : a < b;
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
        return (maxHeap ? "MaxHeap" : "MinHeap") + Arrays.toString(toLevelOrderArray());
    }
}
