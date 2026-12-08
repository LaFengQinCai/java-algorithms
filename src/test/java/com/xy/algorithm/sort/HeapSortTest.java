package com.xy.algorithm.sort;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * {@link HeapSort} 的单元测试。
 */
@DisplayName("HeapSort 堆排序")
class HeapSortTest {

    @Test
    @DisplayName("与 JDK 排序结果一致")
    void shouldSortLikeJdk() {
        SortAssertions.assertSortsLikeJdk(HeapSort::sort);
    }

    @Test
    @DisplayName("已有序数组仍需完整排序（没有早退优化）")
    void shouldHandleSortedInput() {
        int[] data = {1, 2, 3, 4, 5, 6};
        HeapSort.sort(data);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6}, data);
    }

    @Test
    @DisplayName("大量重复元素")
    void shouldHandleDuplicates() {
        int[] data = new int[200];
        for (int i = 0; i < data.length; i++) {
            data[i] = i % 5;
        }
        int[] expected = data.clone();
        Arrays.sort(expected);
        HeapSort.sort(data);
        assertArrayEquals(expected, data);
    }

    @Test
    @DisplayName("空数组与单元素数组")
    void shouldHandleTrivialInput() {
        int[] empty = {};
        HeapSort.sort(empty);
        assertArrayEquals(new int[0], empty);

        int[] single = {-7};
        HeapSort.sort(single);
        assertArrayEquals(new int[]{-7}, single);
    }
}
