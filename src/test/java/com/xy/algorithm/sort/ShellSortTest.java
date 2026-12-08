package com.xy.algorithm.sort;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * {@link ShellSort} 的单元测试。
 */
@DisplayName("ShellSort 希尔排序")
class ShellSortTest {

    @Test
    @DisplayName("与 JDK 排序结果一致")
    void shouldSortLikeJdk() {
        SortAssertions.assertSortsLikeJdk(ShellSort::sort);
    }

    @Test
    @DisplayName("长度为 1 与空数组不报错")
    void shouldHandleTrivialInput() {
        int[] empty = {};
        ShellSort.sort(empty);
        assertArrayEquals(new int[0], empty);

        int[] single = {9};
        ShellSort.sort(single);
        assertArrayEquals(new int[]{9}, single);
    }

    @Test
    @DisplayName("逆序数组能正确升序")
    void shouldSortReversedArray() {
        int[] data = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        ShellSort.sort(data);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}, data);
    }
}
