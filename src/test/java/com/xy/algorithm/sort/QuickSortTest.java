package com.xy.algorithm.sort;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * {@link QuickSort} 的单元测试。
 */
@DisplayName("QuickSort 快速排序")
class QuickSortTest {

    @Test
    @DisplayName("与 JDK 排序结果一致")
    void shouldSortLikeJdk() {
        SortAssertions.assertSortsLikeJdk(QuickSort::sort);
    }

    @Test
    @DisplayName("已有序与完全逆序的大数组也不会退化出错")
    void shouldHandleAdversarialOrders() {
        int size = 2000;
        int[] ascending = new int[size];
        for (int i = 0; i < size; i++) {
            ascending[i] = i;
        }
        int[] descending = new int[size];
        for (int i = 0; i < size; i++) {
            descending[i] = size - i;
        }

        int[] expectedAscending = ascending.clone();
        int[] expectedDescending = descending.clone();
        Arrays.sort(expectedAscending);
        Arrays.sort(expectedDescending);

        QuickSort.sort(ascending);
        QuickSort.sort(descending);
        assertArrayEquals(expectedAscending, ascending);
        assertArrayEquals(expectedDescending, descending);
    }

    @Test
    @DisplayName("大量重复元素不会出问题")
    void shouldHandleManyDuplicates() {
        int size = 1000;
        int[] data = new int[size];
        for (int i = 0; i < size; i++) {
            data[i] = i % 3;
        }
        int[] expected = data.clone();
        Arrays.sort(expected);
        QuickSort.sort(data);
        assertArrayEquals(expected, data);
    }

    @Test
    @DisplayName("空数组与单元素数组")
    void shouldHandleTrivialInput() {
        int[] empty = {};
        QuickSort.sort(empty);
        assertArrayEquals(new int[0], empty);

        int[] single = {5};
        QuickSort.sort(single);
        assertArrayEquals(new int[]{5}, single);
    }
}
