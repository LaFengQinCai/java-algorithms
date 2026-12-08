package com.xy.algorithm.sort;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * {@link MergeSort} 的单元测试。
 */
@DisplayName("MergeSort 归并排序")
class MergeSortTest {

    @Test
    @DisplayName("递归版与 JDK 排序结果一致")
    void shouldSortLikeJdkRecursively() {
        SortAssertions.assertSortsLikeJdk(MergeSort::sort);
    }

    @Test
    @DisplayName("迭代版与 JDK 排序结果一致")
    void shouldSortLikeJdkIteratively() {
        SortAssertions.assertSortsLikeJdk(MergeSort::sortIterative);
    }

    @Test
    @DisplayName("递归版与迭代版结果相同")
    void shouldAgreeBetweenVersions() {
        int[] data = {8, 3, 5, 1, 9, 2, 7, 4, 6, 0, 5};
        int[] recursive = data.clone();
        int[] iterative = data.clone();
        MergeSort.sort(recursive);
        MergeSort.sortIterative(iterative);
        assertArrayEquals(recursive, iterative);
    }

    @Test
    @DisplayName("奇数长度与不整除的分段都能正确处理")
    void shouldHandleOddLength() {
        int[] data = {5, 1, 7};
        MergeSort.sort(data);
        assertArrayEquals(new int[]{1, 5, 7}, data);

        int[] longer = {9, 2, 8, 3, 7, 4, 6, 5, 1};
        MergeSort.sortIterative(longer);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}, longer);
    }
}
