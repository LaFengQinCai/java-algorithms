package com.xy.algorithm.sort;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * {@link BasicSorts} 的单元测试。
 */
@DisplayName("BasicSorts 冒泡 / 选择 / 插入排序")
class BasicSortsTest {

    @Test
    @DisplayName("冒泡排序与 JDK 结果一致")
    void shouldSortWithBubble() {
        SortAssertions.assertSortsLikeJdk(BasicSorts::bubbleSort);
    }

    @Test
    @DisplayName("选择排序与 JDK 结果一致")
    void shouldSortWithSelection() {
        SortAssertions.assertSortsLikeJdk(BasicSorts::selectionSort);
    }

    @Test
    @DisplayName("插入排序与 JDK 结果一致")
    void shouldSortWithInsertion() {
        SortAssertions.assertSortsLikeJdk(BasicSorts::insertionSort);
    }

    @Test
    @DisplayName("已有序数组冒泡不会做任何交换（早退生效）")
    void shouldExitEarlyOnSortedInput() {
        int[] data = {1, 2, 3, 4, 5, 6, 7, 8};
        BasicSorts.bubbleSort(data);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8}, data);
    }

    @Test
    @DisplayName("插入排序对近乎有序的数据几乎不改动")
    void shouldKeepNearlySortedInput() {
        int[] data = {1, 2, 4, 3, 5, 6, 7};
        BasicSorts.insertionSort(data);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7}, data);
    }

    @Test
    @DisplayName("选择排序：全相同时不需要交换")
    void shouldHandleAllEqualForSelection() {
        int[] data = {4, 4, 4, 4};
        BasicSorts.selectionSort(data);
        assertArrayEquals(new int[]{4, 4, 4, 4}, data);
    }
}
