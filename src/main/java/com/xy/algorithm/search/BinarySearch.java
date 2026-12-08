package com.xy.algorithm.search;

/**
 * 二分查找的三种模板。
 *
 * <p>二分的难点从来不是思路，而是<b>边界</b>。写完自己都说不清「循环条件该用
 * {@code left < right} 还是 {@code left <= right}」「{@code right = mid} 还是 {@code mid - 1}」
 * 是否正确。把模板固定下来就能避免这类错误。
 *
 * <p>本类提供两种区间风格，各自配套固定的写法定式：
 * <ul>
 *   <li><b>闭区间</b> {@code [left, right]}：循环条件 {@code left <= right}，
 *       排除中点时用 {@code mid ± 1}。适合作「找到就返回」的查找。</li>
 *   <li><b>半开区间</b> {@code [left, right)}：循环条件 {@code left < right}，
 *       收缩时一端取 {@code mid}、另一端取 {@code mid + 1}。适合作「找边界」，
 *       因为结束时 {@code left == right} 天然就是答案位置，且允许返回 {@code n}（越界值）。</li>
 * </ul>
 *
 * <p>还有一个容易忽略的细节：{@code mid = (left + right) / 2} 在 {@code left} 与
 * {@code right} 都很大时会<b>整型溢出</b>变成负数。统一写成
 * {@code left + ((right - left) >>> 1)}。
 *
 * <p>所有方法的入参都要求数组已升序，复杂度 O(log n)。
 */
public final class BinarySearch {

    private BinarySearch() {
    }

    /**
     * 模板一（闭区间）：查找目标值，找到即返回其下标。
     *
     * @param sorted 升序数组
     * @param target 目标值
     * @return 任意一个匹配的下标；不存在返回 -1
     */
    public static int search(int[] sorted, int target) {
        int left = 0;
        int right = sorted.length - 1;
        while (left <= right) {
            int mid = left + ((right - left) >>> 1);
            if (sorted[mid] == target) {
                return mid;
            }
            if (sorted[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    /**
     * 模板二（半开区间）：返回第一个大于等于 target 的位置，即下界。
     *
     * <p>返回值可能是 {@code sorted.length}，表示所有元素都小于 target。
     *
     * @param sorted 升序数组
     * @param target 目标值
     * @return 下界下标
     */
    public static int lowerBound(int[] sorted, int target) {
        int left = 0;
        int right = sorted.length;
        while (left < right) {
            int mid = left + ((right - left) >>> 1);
            if (sorted[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    /**
     * 模板三（半开区间）：返回第一个严格大于 target 的位置，即上界。
     *
     * <p>与下界配合可以算出 target 出现的区间：{@code [lowerBound, upperBound)}。
     *
     * @param sorted 升序数组
     * @param target 目标值
     * @return 上界下标
     */
    public static int upperBound(int[] sorted, int target) {
        int left = 0;
        int right = sorted.length;
        while (left < right) {
            int mid = left + ((right - left) >>> 1);
            if (sorted[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    /**
     * 目标值第一次出现的下标。
     *
     * @param sorted 升序数组
     * @param target 目标值
     * @return 下标；不存在返回 -1
     */
    public static int firstIndex(int[] sorted, int target) {
        int index = lowerBound(sorted, target);
        return index < sorted.length && sorted[index] == target ? index : -1;
    }

    /**
     * 目标值最后一次出现的下标。
     *
     * @param sorted 升序数组
     * @param target 目标值
     * @return 下标；不存在返回 -1
     */
    public static int lastIndex(int[] sorted, int target) {
        int index = upperBound(sorted, target) - 1;
        return index >= 0 && sorted[index] == target ? index : -1;
    }

    /**
     * 目标值出现的区间。
     *
     * @param sorted 升序数组
     * @param target 目标值
     * @return 长度为 2 的数组；不存在时返回 {@code {-1, -1}}
     */
    public static int[] firstAndLast(int[] sorted, int target) {
        return new int[]{firstIndex(sorted, target), lastIndex(sorted, target)};
    }

    /**
     * 目标值出现次数。用上下界相减，不用逐个扫描。
     *
     * @param sorted 升序数组
     * @param target 目标值
     * @return 出现次数
     */
    public static int countOccurrences(int[] sorted, int target) {
        return upperBound(sorted, target) - lowerBound(sorted, target);
    }
}
