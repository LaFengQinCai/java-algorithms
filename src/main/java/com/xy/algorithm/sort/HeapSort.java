package com.xy.algorithm.sort;

/**
 * 堆排序：先建大顶堆，然后反复把堆顶（最大值）换到末尾并缩小堆。
 *
 * <p>两步走：
 * <ol>
 *   <li><b>建堆</b>：从最后一个非叶子节点倒着下沉，O(n)。</li>
 *   <li><b>排序</b>：把堆顶换到末尾，堆范围减一，对新堆顶下沉恢复堆序，重复 n-1 次，O(n log n)。</li>
 * </ol>
 *
 * <p>它的独特价值是：<b>原地</b>（O(1) 额外空间）且<b>最坏情况也是 O(n log n)</b>，
 * 这两点快排做不到。代价是常数因子大、访问跨度大导致缓存不友好，实测通常比快排慢。
 *
 * <p>不稳定：堆顶与末尾的交换是远距离的，会打乱相等元素的顺序。
 */
public final class HeapSort {

    private HeapSort() {
    }

    /**
     * 堆排序。
     *
     * @param data 待排序数组，原地修改
     */
    public static void sort(int[] data) {
        int length = data.length;
        for (int i = (length >>> 1) - 1; i >= 0; i--) {
            siftDown(data, i, length);
        }
        for (int end = length - 1; end > 0; end--) {
            swap(data, 0, end);
            siftDown(data, 0, end);
        }
    }

    /**
     * 在长度 {@code size} 的堆内下沉节点。
     *
     * @param data  堆数组
     * @param index 开始下沉的下标
     * @param size  当前堆的有效长度（不含已排好序的尾部）
     */
    private static void siftDown(int[] data, int index, int size) {
        int value = data[index];
        int half = size >>> 1;
        while (index < half) {
            int child = (index << 1) + 1;
            int right = child + 1;
            if (right < size && data[right] > data[child]) {
                child = right;
            }
            if (data[child] <= value) {
                break;
            }
            data[index] = data[child];
            index = child;
        }
        data[index] = value;
    }

    private static void swap(int[] data, int a, int b) {
        int temp = data[a];
        data[a] = data[b];
        data[b] = temp;
    }
}
