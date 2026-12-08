package com.xy.algorithm.sort;

/**
 * 三种 O(n²) 基础排序：冒泡、选择、插入。
 *
 * <p>它们在实际项目里几乎不会被直接使用（{@code Arrays.sort} 更快），但必须掌握，原因有二：
 * 一是它们把「比较、交换、已有顺序的利用」这三件事讲得最直白；
 * 二是插入排序是所有工业级排序的<b>底层收尾手段</b>——数据量小于阈值（JDK 里是 47 附近）时，
 * 快排和归并都会切成插入排序，因为小数组上它的常数因子最小。
 *
 * <p>三者都是原地排序，空间 O(1)。稳定性：冒泡和插入<b>稳定</b>，选择排序<b>不稳定</b>
 * （交换会跨越相等的元素）。
 */
public final class BasicSorts {

    private BasicSorts() {
    }

    /**
     * 冒泡排序：相邻逆序则交换，每轮把当前最大值「冒」到末尾。
     *
     * <p>加一个 {@code swapped} 标记：某一轮没有任何交换，说明已经有序，可以提前退出。
     * 因此对近乎有序的输入，最好情况能到 O(n)。
     *
     * @param data 待排序数组，原地修改
     */
    public static void bubbleSort(int[] data) {
        for (int end = data.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) {
                if (data[i] > data[i + 1]) {
                    swap(data, i, i + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                return;
            }
        }
    }

    /**
     * 选择排序：每轮从未排序区间里挑出最小值，放到区间首位。
     *
     * <p>特点是比较次数固定为 n(n-1)/2，但<b>交换最多只有 n-1 次</b>，
     * 所以在「交换成本远高于比较」的场景（比如元素很大）反而有优势。
     *
     * @param data 待排序数组，原地修改
     */
    public static void selectionSort(int[] data) {
        for (int start = 0; start < data.length - 1; start++) {
            int minIndex = start;
            for (int i = start + 1; i < data.length; i++) {
                if (data[i] < data[minIndex]) {
                    minIndex = i;
                }
            }
            if (minIndex != start) {
                swap(data, start, minIndex);
            }
        }
    }

    /**
     * 插入排序：把当前元素插入到左侧已排序区间的正确位置。
     *
     * <p>实现上用「先存值、再整体后移」而不是反复 {@code swap}，少一半赋值。
     * 对近乎有序的数据接近 O(n)，这是它作为小数组兜底方案的根本原因。
     *
     * @param data 待排序数组，原地修改
     */
    public static void insertionSort(int[] data) {
        for (int i = 1; i < data.length; i++) {
            int current = data[i];
            int j = i - 1;
            while (j >= 0 && data[j] > current) {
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
