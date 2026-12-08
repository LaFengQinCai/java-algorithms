package com.xy.algorithm.search;

/**
 * 二分查找的常见变形。
 *
 * <p>这些题看起来各不相同，本质上都是「在<b>某个单调的判定条件</b>上二分」：
 * 只要能把问题写成「满足条件的最大/最小位置」，就能二分。最后一个方法
 * {@link #integerSqrt(int)} 就是纯粹的「答案二分」——数组都不存在，二分的对象是答案本身。
 */
public final class BinarySearchVariants {

    private BinarySearchVariants() {
    }

    /**
     * 在旋转过的升序数组中查找目标值。
     *
     * <p>旋转数组的特点是：从中间切开，<b>至少有一半仍然有序</b>。先判断哪一半有序，
     * 再看 target 是否落在那一半的值域内，据此决定舍弃哪一半。
     *
     * @param nums   旋转后的升序数组（无重复元素）
     * @param target 目标值
     * @return 下标；不存在返回 -1
     */
    public static int searchInRotated(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + ((right - left) >>> 1);
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[left] <= nums[mid]) {
                // 左半有序
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                // 右半有序
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    /**
     * 旋转数组中的最小值。
     *
     * <p>关键比较对象是 {@code nums[right]}：若 {@code nums[mid] > nums[right]}，
     * 说明最小值一定在 mid 右侧；否则最小值在左侧（含 mid）。
     *
     * @param nums 旋转后的升序数组（无重复元素）
     * @return 最小值
     */
    public static int findMinInRotated(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = left + ((right - left) >>> 1);
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return nums[left];
    }

    /**
     * 峰值元素的下标。
     *
     * <p>定义 {@code nums[n] = -∞}，相邻元素不相等。若 {@code nums[mid] > nums[mid+1]}，
     * 说明峰值在左侧（含 mid）；否则在右侧。这样每次都能舍弃一半，不需要数组整体有序。
     *
     * @param nums 无相邻重复的数组
     * @return 任一个峰值元素的下标
     */
    public static int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = left + ((right - left) >>> 1);
            if (nums[mid] > nums[mid + 1]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    /**
     * 目标值的插入位置；存在时返回其下标，等价于下界。
     *
     * @param sorted 升序数组
     * @param target 目标值
     * @return 插入位置，取值 {@code [0, sorted.length]}
     */
    public static int insertPosition(int[] sorted, int target) {
        return BinarySearch.lowerBound(sorted, target);
    }

    /**
     * 整数平方根下界：最大的 {@code x} 使 {@code x * x <= n}。
     *
     * <p>这是典型的「答案二分」——二分的不是数组下标，而是答案的取值范围
     * {@code [0, n]}。判定条件 {@code mid * mid <= n} 随 mid 单调，所以可以二分。
     * 乘法用 {@code long} 承接，避免 {@code mid * mid} 溢出。
     *
     * @param n 非负整数
     * @return 平方根下界
     * @throws IllegalArgumentException n 为负时抛出
     */
    public static int integerSqrt(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("不能对负数求整数平方根: " + n);
        }
        int low = 0;
        int high = n;
        int answer = 0;
        while (low <= high) {
            int mid = low + ((high - low) >>> 1);
            if ((long) mid * mid <= n) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return answer;
    }
}
