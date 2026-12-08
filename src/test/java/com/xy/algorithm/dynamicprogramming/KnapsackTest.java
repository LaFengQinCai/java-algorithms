package com.xy.algorithm.dynamicprogramming;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link Knapsack} 的单元测试。
 */
@DisplayName("Knapsack 背包问题")
class KnapsackTest {

    @Test
    @DisplayName("0-1 背包：每件物品最多取一次")
    void shouldSolveKnapsack01() {
        int[] weights = {1, 3, 4, 5};
        int[] values = {1, 4, 5, 7};
        assertEquals(9, Knapsack.knapsack01(weights, values, 7));
        assertEquals(0, Knapsack.knapsack01(weights, values, 0));
        assertEquals(1, Knapsack.knapsack01(weights, values, 1));
    }

    @Test
    @DisplayName("0-1 背包：装不下任何物品")
    void shouldHandleEmptyKnapsack() {
        assertEquals(0, Knapsack.knapsack01(new int[]{5}, new int[]{10}, 3));
        assertEquals(0, Knapsack.knapsack01(new int[0], new int[0], 10));
    }

    @Test
    @DisplayName("完全背包：同一物品可以重复取")
    void shouldSolveCompleteKnapsack() {
        int[] weights = {2, 3, 4};
        int[] values = {3, 4, 5};
        assertEquals(12, Knapsack.completeKnapsack(weights, values, 8));
        assertEquals(0, Knapsack.completeKnapsack(weights, values, 1));
        assertEquals(3, Knapsack.completeKnapsack(new int[]{2}, new int[]{3}, 3));
    }

    @Test
    @DisplayName("完全背包的解不小于 0-1 背包（可重复用一定不差）")
    void shouldCompareTwoModes() {
        int[] weights = {2, 3, 4};
        int[] values = {3, 4, 5};
        assertTrue(Knapsack.completeKnapsack(weights, values, 10)
                >= Knapsack.knapsack01(weights, values, 10));
    }

    @Test
    @DisplayName("分割等和子集")
    void shouldCheckPartition() {
        assertTrue(Knapsack.canPartition(new int[]{1, 5, 11, 5}));
        assertFalse(Knapsack.canPartition(new int[]{1, 2, 3, 5}));
        assertTrue(Knapsack.canPartition(new int[]{2, 2}));
        assertFalse(Knapsack.canPartition(new int[]{1}), "总和为奇数直接排除");
        assertFalse(Knapsack.canPartition(new int[]{1, 2, 5}), "总和 8、目标 4，凑不出来");
        assertTrue(Knapsack.canPartition(new int[]{1, 2, 3}), "3 恰好等于总和的一半");
    }

    @Test
    @DisplayName("参数校验")
    void shouldValidateArguments() {
        assertThrows(IllegalArgumentException.class,
                () -> Knapsack.knapsack01(new int[]{1}, new int[]{1, 2}, 5));
        assertThrows(IllegalArgumentException.class,
                () -> Knapsack.knapsack01(new int[]{1}, new int[]{1}, -1));
        assertThrows(IllegalArgumentException.class,
                () -> Knapsack.completeKnapsack(new int[]{1}, new int[]{1}, -5));
    }
}
