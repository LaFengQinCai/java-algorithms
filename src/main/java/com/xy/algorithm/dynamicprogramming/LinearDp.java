package com.xy.algorithm.dynamicprogramming;

/**
 * 线性动态规划：状态沿一个方向递推，每个状态只依赖前面有限个状态。
 *
 * <p>四个典型问题，覆盖线性 DP 的三种套路：
 * <ul>
 *   <li><b>爬楼梯 / 打家劫舍</b>：{@code dp[i]} 只看前一两项，可以用滚动变量把空间压到 O(1)。</li>
 *   <li><b>最大子数组和</b>：状态定义成「以 i 结尾」而不是「前 i 个」，这样转移才闭合。</li>
 *   <li><b>最长递增子序列</b>：朴素 O(n²)，用「维护每个长度的最小结尾」+ 二分做到 O(n log n)。</li>
 * </ul>
 *
 * <p>写线性 DP 的固定四步：定义状态 → 写转移 → 确定初值 → 确定遍历顺序与答案位置。
 * 其中<b>状态定义</b>是最关键的一步，定义错了转移写不出来。
 */
public final class LinearDp {

    private LinearDp() {
    }

    /**
     * 爬楼梯：每次走 1 或 2 级，有多少种走法。
     *
     * <p>{@code f(n) = f(n-1) + f(n-2)}，就是斐波那契。用三个变量滚动，空间 O(1)。
     *
     * @param n 台阶数，须大于 0
     * @return 走法数
     * @throws IllegalArgumentException n 非正时抛出
     */
    public static int climbStairs(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("台阶数必须为正数: " + n);
        }
        if (n <= 2) {
            return n;
        }
        int twoStepsBefore = 1;
        int oneStepBefore = 2;
        for (int i = 3; i <= n; i++) {
            int current = twoStepsBefore + oneStepBefore;
            twoStepsBefore = oneStepBefore;
            oneStepBefore = current;
        }
        return oneStepBefore;
    }

    /**
     * 打家劫舍：相邻房屋不能同时偷，求最大金额。
     *
     * <p>{@code dp[i] = max(dp[i-1], dp[i-2] + nums[i])}。两个滚动变量即可。
     *
     * @param nums 每家的金额，非负
     * @return 最大金额
     */
    public static int rob(int[] nums) {
        int previous = 0;
        int current = 0;
        for (int amount : nums) {
            int next = Math.max(current, previous + amount);
            previous = current;
            current = next;
        }
        return current;
    }

    /**
     * 最大子数组和（连续）。
     *
     * <p>Kadane：{@code dp[i] = max(nums[i], dp[i-1] + nums[i])}，含义是「以 i 结尾的最大和」。
     * 一旦前面累计变成负数，就丢掉重新开始。全程负数的数组也能正确返回最大的那个负数。
     *
     * @param nums 整数数组，非空
     * @return 最大连续子数组和
     * @throws IllegalArgumentException 数组为空时抛出
     */
    public static int maxSubArray(int[] nums) {
        if (nums.length == 0) {
            throw new IllegalArgumentException("数组不能为空");
        }
        int best = nums[0];
        int endingHere = nums[0];
        for (int i = 1; i < nums.length; i++) {
            endingHere = Math.max(nums[i], endingHere + nums[i]);
            best = Math.max(best, endingHere);
        }
        return best;
    }

    /**
     * 最长严格递增子序列长度。
     *
     * <p>O(n log n) 解法：维护数组 {@code tails}，{@code tails[len]} 表示「长度为 len+1 的递增子序列
     * 的最小结尾值」。这个数组天然递增，所以更新时可以用二分定位要替换的位置。
     * 注意 {@code tails} 本身<b>不是</b>某个合法的递增子序列，只是「最优结尾」的记录。
     *
     * @param nums 整数数组
     * @return 最长递增子序列长度
     */
    public static int lengthOfLIS(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int[] tails = new int[nums.length];
        int length = 0;
        for (int value : nums) {
            int low = 0;
            int high = length;
            while (low < high) {
                int mid = low + ((high - low) >>> 1);
                if (tails[mid] < value) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }
            tails[low] = value;
            if (low == length) {
                length++;
            }
        }
        return length;
    }

    /**
     * 买卖股票的最佳时机：只允许一次买卖，求最大利润。
     *
     * <p>一次遍历，边扫边记录「到今天为止的最低价格」，用当天价格减它更新最大利润。
     *
     * @param prices 每日价格
     * @return 最大利润；无法获利返回 0
     */
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int best = 0;
        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            best = Math.max(best, price - minPrice);
        }
        return best;
    }
}
