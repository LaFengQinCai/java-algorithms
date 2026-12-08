package com.xy.algorithm.sort;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * {@link CountingSort} 的单元测试。
 */
@DisplayName("CountingSort 计数排序")
class CountingSortTest {

    @Test
    @DisplayName("与 JDK 排序结果一致（含负数）")
    void shouldSortLikeJdk() {
        SortAssertions.assertSortsLikeJdk(CountingSort::sort);
    }

    @Test
    @DisplayName("值域过宽时抛 IllegalArgumentException")
    void shouldRejectWideRange() {
        int[] data = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        assertThrows(IllegalArgumentException.class, () -> CountingSort.sort(data));
    }

    @Test
    @DisplayName("小值域内的负数与重复值")
    void shouldSortSmallRangeWithNegatives() {
        int[] data = {-2, 3, -2, 0, 3, -5, 0};
        CountingSort.sort(data);
        assertArrayEquals(new int[]{-5, -2, -2, 0, 0, 3, 3}, data);
    }

    @Test
    @DisplayName("空数组与单元素数组")
    void shouldHandleTrivialInput() {
        int[] empty = {};
        CountingSort.sort(empty);
        assertArrayEquals(new int[0], empty);

        int[] single = {-1};
        CountingSort.sort(single);
        assertArrayEquals(new int[]{-1}, single);
    }

    @Test
    @DisplayName("全部相同的元素")
    void shouldHandleAllEqual() {
        int[] data = {6, 6, 6, 6, 6};
        CountingSort.sort(data);
        assertArrayEquals(new int[]{6, 6, 6, 6, 6}, data);
    }
}
