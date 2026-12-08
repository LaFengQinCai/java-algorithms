package com.xy.algorithm.search;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link BinarySearchVariants} 的单元测试。
 */
@DisplayName("BinarySearchVariants 二分查找变形")
class BinarySearchVariantsTest {

    @Test
    @DisplayName("旋转数组查找：目标在左半、右半、不存在")
    void shouldSearchInRotatedArray() {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        assertEquals(4, BinarySearchVariants.searchInRotated(nums, 0));
        assertEquals(0, BinarySearchVariants.searchInRotated(nums, 4));
        assertEquals(6, BinarySearchVariants.searchInRotated(nums, 2));
        assertEquals(-1, BinarySearchVariants.searchInRotated(nums, 3));
    }

    @Test
    @DisplayName("旋转数组查找：未旋转与单元素数组")
    void shouldSearchInUnrotatedArray() {
        assertEquals(1, BinarySearchVariants.searchInRotated(new int[]{1, 3, 5}, 3));
        assertEquals(0, BinarySearchVariants.searchInRotated(new int[]{7}, 7));
        assertEquals(-1, BinarySearchVariants.searchInRotated(new int[]{7}, 8));
    }

    @Test
    @DisplayName("旋转数组求最小值")
    void shouldFindMinInRotatedArray() {
        assertEquals(1, BinarySearchVariants.findMinInRotated(new int[]{3, 4, 5, 1, 2}));
        assertEquals(0, BinarySearchVariants.findMinInRotated(new int[]{4, 5, 6, 7, 0, 1, 2}));
        assertEquals(1, BinarySearchVariants.findMinInRotated(new int[]{1, 2, 3}));
        assertEquals(1, BinarySearchVariants.findMinInRotated(new int[]{2, 1}));
        assertEquals(9, BinarySearchVariants.findMinInRotated(new int[]{9}));
    }

    @Test
    @DisplayName("找到的下标确实是峰值（比相邻元素都大）")
    void shouldFindPeakElement() {
        int[][] cases = {
                {1, 2, 3, 1},
                {1, 2, 1, 3, 5, 6, 4},
                {5},
                {1, 2},
                {2, 1}
        };
        for (int[] nums : cases) {
            int index = BinarySearchVariants.findPeakElement(nums);
            boolean leftOk = index == 0 || nums[index] > nums[index - 1];
            boolean rightOk = index == nums.length - 1 || nums[index] > nums[index + 1];
            assertTrue(leftOk && rightOk, "下标 " + index + " 不是峰值，数组: " + java.util.Arrays.toString(nums));
        }
    }

    @Test
    @DisplayName("插入位置：插入后数组仍有序")
    void shouldFindInsertPosition() {
        int[] sorted = {1, 3, 5, 6};
        assertEquals(0, BinarySearchVariants.insertPosition(sorted, 0));
        assertEquals(2, BinarySearchVariants.insertPosition(sorted, 4));
        assertEquals(1, BinarySearchVariants.insertPosition(sorted, 3));
        assertEquals(4, BinarySearchVariants.insertPosition(sorted, 7));
    }

    @Test
    @DisplayName("整数平方根下界（答案二分）")
    void shouldComputeIntegerSqrt() {
        assertEquals(0, BinarySearchVariants.integerSqrt(0));
        assertEquals(1, BinarySearchVariants.integerSqrt(1));
        assertEquals(1, BinarySearchVariants.integerSqrt(3));
        assertEquals(2, BinarySearchVariants.integerSqrt(4));
        assertEquals(2, BinarySearchVariants.integerSqrt(8));
        assertEquals(3, BinarySearchVariants.integerSqrt(15));
        assertEquals(4, BinarySearchVariants.integerSqrt(16));
        assertEquals(46340, BinarySearchVariants.integerSqrt(Integer.MAX_VALUE));
    }

    @Test
    @DisplayName("负数求平方根抛 IllegalArgumentException")
    void shouldRejectNegativeSqrt() {
        assertThrows(IllegalArgumentException.class, () -> BinarySearchVariants.integerSqrt(-1));
    }
}
