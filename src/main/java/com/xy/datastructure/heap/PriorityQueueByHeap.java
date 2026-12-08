package com.xy.datastructure.heap;

/**
 * 基于 {@link BinaryHeap} 的优先队列。
 *
 * <p>优先队列不是一种新的数据结构，它就是「堆 + 队列语义」：
 * 入队 = 压堆，出队 = 弹堆顶，所以出队顺序由优先级决定而不是到达顺序。
 *
 * <p>JDK 对照：{@code java.util.PriorityQueue} 默认是<b>小顶堆</b>，要做大顶堆得传
 * {@code Comparator.reverseOrder()}。另外它不保证迭代顺序有序，想按序取只能循环 {@code poll()}。
 *
 * <p>操作复杂度：{@code offer}/{@code poll} O(log n)，{@code peek} O(1)。
 */
public class PriorityQueueByHeap {

    private final BinaryHeap heap;

    /** 创建按小顶堆出队的优先队列（最小值优先）。 */
    public PriorityQueueByHeap() {
        this(false);
    }

    /**
     * 创建优先队列。
     *
     * @param maxFirst {@code true} 表示最大值优先，{@code false} 表示最小值优先
     */
    public PriorityQueueByHeap(boolean maxFirst) {
        this.heap = new BinaryHeap(maxFirst);
    }

    /**
     * 是否最大值优先。
     *
     * @return 最大值优先返回 {@code true}
     */
    public boolean isMaxFirst() {
        return heap.isMaxHeap();
    }

    /**
     * 入队。
     *
     * @param value 待入队的值
     */
    public void offer(int value) {
        heap.push(value);
    }

    /**
     * 出队，返回优先级最高的元素。
     *
     * @return 队首元素
     */
    public int poll() {
        return heap.pop();
    }

    /**
     * 查看队首但不弹出。
     *
     * @return 队首元素
     */
    public int peek() {
        return heap.peek();
    }

    /**
     * 元素个数。
     *
     * @return 队列长度
     */
    public int size() {
        return heap.size();
    }

    /**
     * 是否为空。
     *
     * @return 无元素时为 {@code true}
     */
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    /** 清空队列。 */
    public void clear() {
        heap.clear();
    }

    /**
     * 按优先级顺序取空队列。
     *
     * @return 出队顺序数组
     */
    public int[] drainAll() {
        return heap.drain();
    }

    @Override
    public String toString() {
        return "PriorityQueueByHeap" + java.util.Arrays.toString(heap.toLevelOrderArray());
    }
}
