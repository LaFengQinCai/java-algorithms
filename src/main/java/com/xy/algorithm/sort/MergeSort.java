package com.xy.algorithm.sort;

/**
 * 归并排序：分治 + 合并两个有序数组。
 *
 * <p>思路：把数组从中间劈开，左右各自排好序，再把两个有序段合并成一个有序段。
 * 合并时用两个指针比较头部，谁小先取谁——这一步只要 {@code <=} 就取左边，
 * 相等元素的前后顺序就不会被打乱，所以归并是<b>稳定排序</b>。
 *
 * <p>复杂度：任何输入都是 O(n log n)，代价是合并需要一块 O(n) 的辅助数组。
 * 这也让它成为链表排序和外部排序的首选——链表合并不需要额外内存，外部排序可以把数据分段喂进来。
 *
 * <p>JDK 的 {@code Arrays.sort(Object[])} 用的 TimSort 就是归并排序的工程化改进版。
 */
public final class MergeSort {

    private MergeSort() {
    }

    /**
     * 自上而下递归版。
     *
     * @param data 待排序数组，原地修改
     */
    public static void sort(int[] data) {
        if (data.length < 2) {
            return;
        }
        int[] buffer = new int[data.length];
        sort(data, buffer, 0, data.length - 1);
    }

    /**
     * 自下而上迭代版：从长度为 1 的有序块开始，两两合并，块长翻倍。
     *
     * <p>省掉了递归调用，适合不想动用方法栈的场景。
     *
     * @param data 待排序数组，原地修改
     */
    public static void sortIterative(int[] data) {
        int length = data.length;
        if (length < 2) {
            return;
        }
        int[] buffer = new int[length];
        for (int width = 1; width < length; width *= 2) {
            for (int low = 0; low < length - width; low += width * 2) {
                int mid = low + width - 1;
                int high = Math.min(low + width * 2 - 1, length - 1);
                merge(data, buffer, low, mid, high);
            }
        }
    }

    private static void sort(int[] data, int[] buffer, int low, int high) {
        if (low >= high) {
            return;
        }
        int mid = low + ((high - low) >>> 1);
        sort(data, buffer, low, mid);
        sort(data, buffer, mid + 1, high);
        if (data[mid] <= data[mid + 1]) {
            return;
        }
        merge(data, buffer, low, mid, high);
    }

    /** 合并 [low, mid] 与 [mid+1, high] 两段有序区间。 */
    private static void merge(int[] data, int[] buffer, int low, int mid, int high) {
        System.arraycopy(data, low, buffer, low, high - low + 1);
        int left = low;
        int right = mid + 1;
        int write = low;
        while (left <= mid && right <= high) {
            // 相等时取左边，保证稳定
            if (buffer[left] <= buffer[right]) {
                data[write++] = buffer[left++];
            } else {
                data[write++] = buffer[right++];
            }
        }
        while (left <= mid) {
            data[write++] = buffer[left++];
        }
        while (right <= high) {
            data[write++] = buffer[right++];
        }
    }
}
