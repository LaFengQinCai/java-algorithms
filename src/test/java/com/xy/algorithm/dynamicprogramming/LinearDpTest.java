package com.xy.algorithm.dynamicprogramming;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * {@link LinearDp} 的单元测试。
 */
@DisplayName("LinearDp 线性动态规划")
class LinearDpTest {

    @Test
    @DisplayName("爬楼梯：斐波那契式递推")
    void shouldClimbStairs() {
        assertEquals(1, LinearDp.climbStairs(1));
        assertEquals(2, LinearDp.climbStairs(2));
        assertEquals(3, LinearDp.climbStairs(3));
        assertEquals(5, LinearDp.climbStairs(4));
        assertEquals(8, LinearDp.climbStairs(5));
        assertEquals(1836311903, LinearDp.climbStairs(45));
    }

    @Test
    @DisplayName("爬楼梯：非法输入")
    void shouldRejectInvalidStairs() {
        assertThrows(IllegalArgumentException.class, () -> LinearDp.climbStairs(0));
        assertThrows(IllegalArgumentException.class, () -> LinearDp.climbStairs(-1));
    }

    @Test
    @DisplayName("打家劫舍：相邻不能同时选")
    void shouldRobHouses() {
        assertEquals(4, LinearDp.rob(new int[]{1, 2, 3, 1}));
        assertEquals(12, LinearDp.rob(new int[]{2, 7, 9, 3, 1}));
        assertEquals(0, LinearDp.rob(new int[0]));
        assertEquals(5, LinearDp.rob(new int[]{5}));
        assertEquals(12, LinearDp.rob(new int[]{2, 7, 9, 3, 1, 0, 0}));
    }

    @Test
    @DisplayName("最大子数组和：Kadane")
    void shouldComputeMaxSubArray() {
        assertEquals(6, LinearDp.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        assertEquals(-1, LinearDp.maxSubArray(new int[]{-3, -1, -2}), "全负数返回最大的那个");
        assertEquals(5, LinearDp.maxSubArray(new int[]{5}));
        assertEquals(10, LinearDp.maxSubArray(new int[]{1, 2, 3, 4}));
    }

    @Test
    @DisplayName("最长递增子序列")
    void shouldComputeLIS() {
        assertEquals(4, LinearDp.lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
        assertEquals(6, LinearDp.lengthOfLIS(new int[]{1, 2, 3, 4, 5, 6}));
        assertEquals(1, LinearDp.lengthOfLIS(new int[]{7, 7, 7, 7}), "严格递增，重复值不算");
        assertEquals(0, LinearDp.lengthOfLIS(new int[0]));
        assertEquals(6, LinearDp.lengthOfLIS(new int[]{0, 8, 4, 12, 2, 10, 6, 14, 1, 9, 5, 13, 3, 11, 7, 15}));
    }

    @Test
    @DisplayName("买卖股票一次交易的最大利润")
    void shouldComputeMaxProfit() {
        assertEquals(5, LinearDp.maxProfit(new int[]{7, 1, 5, 3, 6, 4}));
        assertEquals(0, LinearDp.maxProfit(new int[]{7, 6, 4, 3, 1}), "一路下跌无法获利");
        assertEquals(0, LinearDp.maxProfit(new int[0]));
        assertEquals(2, LinearDp.maxProfit(new int[]{2, 4, 1}));
    }
}
