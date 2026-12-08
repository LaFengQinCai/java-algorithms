package com.xy.algorithm.sort;

/**
 * 计数排序：不比较元素大小，而是直接统计每个值出现了几次。
 *
 * <p>做法：先找出最小值和最大值，开一个长度为「值域宽度」的计数数组，
 * 统计每个值出现次数，再累加成前缀和，最后从后往前扫描原数组把元素放到正确位置。
 *
 * <p>复杂度 O(n + k)（k 为值域宽度），比任何比较排序的 O(n log n) 下界还快——
 * 因为它<b>没有做比较</b>，不受 Ω(n log n) 下界的约束。代价是：
 * <ul>
 *   <li>只能排整数（或其他可离散化的值）。</li>
 *   <li>值域不能太大，否则计数数组吃掉大量内存。</li>
 * </ul>
 *
 * <p>从后往前扫描是为了<b>稳定</b>：相同值的元素后出现的后放，相对顺序保持不变。
 * 这个性质正是 {@link RadixSort} 能工作的前提。
 */
public final class CountingSort {

    /** 值域宽度上限，防止误用导致内存爆掉。 */
    private static final long MAX_RANGE = 10_000_000L;

    private CountingSort() {
    }

    /**
     * 计数排序，支持负数（通过偏移量搬移）。
     *
     * @param data 待排序数组，原地修改
     * @throws IllegalArgumentException 值域宽度超过上限时抛出
     */
    public static void sort(int[] data) {
        if (data.length < 2) {
            return;
        }
        int min = data[0];
        int max = data[0];
        for (int value : data) {
            min = Math.min(min, value);
            max = Math.max(max, value);
        }
        long rangeWidth = (long) max - (long) min + 1;
        if (rangeWidth > MAX_RANGE) {
            throw new IllegalArgumentException("值域过宽（" + rangeWidth + "），不适合计数排序");
        }
        int range = (int) rangeWidth;

        int[] count = new int[range];
        for (int value : data) {
            count[value - min]++;
        }
        for (int i = 1; i < range; i++) {
            count[i] += count[i - 1];
        }

        int[] output = new int[data.length];
        // 逆序扫描保证稳定：相同值的元素保持原有前后关系
        for (int i = data.length - 1; i >= 0; i--) {
            output[--count[data[i] - min]] = data[i];
        }
        System.arraycopy(output, 0, data, 0, data.length);
    }
}
