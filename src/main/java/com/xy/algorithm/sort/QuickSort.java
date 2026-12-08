package com.xy.algorithm.sort;

import java.util.Random;

/**
 * 快速排序：选一个基准，把数组分成「小于基准」「大于基准」两段，再分别递归。
 *
 * <p>平均 O(n log n)，是实测最快的通用排序。但它有个致命弱点：
 * 如果每次都选到最差的基准（有序输入 + 固定选末尾），会退化成 O(n²)。
 *
 * <p>两种常见对策，这里都体现了：
 * <ul>
 *   <li><b>随机基准</b>：随机挑一个位置当基准换到末尾，让「最坏输入」无法被构造。</li>
 *   <li><b>小数组切插入排序</b>：分段长度小于阈值时直接插入排序，减少递归层数与函数调用开销。</li>
 * </ul>
 *
 * <p>原地排序，空间 O(log n)（递归栈）；<b>不稳定</b>
 * （分区时的远距离交换会打乱相等元素的相对顺序）。
 */
public final class QuickSort {

    /** 小于该阈值时改用插入排序。JDK 里这个值是 47 附近。 */
    private static final int INSERTION_THRESHOLD = 16;

    /** 固定种子，保证测试可复现。 */
    private static final Random RANDOM = new Random(20240501L);

    private QuickSort() {
    }

    /**
     * 快速排序。
     *
     * @param data 待排序数组，原地修改
     */
    public static void sort(int[] data) {
        sort(data, 0, data.length - 1);
    }

    private static void sort(int[] data, int low, int high) {
        if (high - low + 1 <= INSERTION_THRESHOLD) {
            insertionSort(data, low, high);
            return;
        }
        int pivotIndex = partition(data, low, high);
        sort(data, low, pivotIndex - 1);
        sort(data, pivotIndex + 1, high);
    }

    /** Lomuto 分区：随机基准换到末尾，把小于基准的挪到左边，返回基准最终位置。 */
    private static int partition(int[] data, int low, int high) {
        int randomIndex = low + RANDOM.nextInt(high - low + 1);
        swap(data, randomIndex, high);
        int pivot = data[high];
        int write = low;
        for (int i = low; i < high; i++) {
            if (data[i] < pivot) {
                swap(data, write, i);
                write++;
            }
        }
        swap(data, write, high);
        return write;
    }

    private static void insertionSort(int[] data, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            int current = data[i];
            int j = i - 1;
            while (j >= low && data[j] > current) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = current;
        }
    }

    private static void swap(int[] data, int a, int b) {
        int temp = data[a];
        data[a] = data[b];
        data[b] = temp;
    }
}
