package com.xy.algorithm.sort;

/**
 * 希尔排序：带增量的插入排序。
 *
 * <p>插入排序的弱点是「一个很小的元素在很靠后的位置」时，要一步一步往前挪，代价 O(n)。
 * 希尔排序的做法是先在<b>大步长</b>上做插入排序，把元素快速搬到大致的位置，
 * 再逐步缩小步长，最后当步长为 1 时数组已经「基本有序」，插入排序只需 O(n)。
 *
 * <p>这就是它突破 O(n²) 的思路，但因为复杂度依赖增量序列，
 * 至今没有严格的最坏情况证明。本实现用最简单的 {@code gap = n/2, n/4, ..., 1}。
 *
 * <p>原地排序，空间 O(1)；<b>不稳定</b>（相同元素会被分到不同增量组里，可能跨组交换）。
 */
public final class ShellSort {

    private ShellSort() {
    }

    /**
     * 希尔排序。
     *
     * @param data 待排序数组，原地修改
     */
    public static void sort(int[] data) {
        for (int gap = data.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < data.length; i++) {
                int current = data[i];
                int j = i - gap;
                while (j >= 0 && data[j] > current) {
                    data[j + gap] = data[j];
                    j -= gap;
                }
                data[j + gap] = current;
            }
        }
    }
}
