package com.xy.algorithm.sort;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * {@link RadixSort} 的单元测试。
 */
@DisplayName("RadixSort 基数排序")
class RadixSortTest {

    @Test
    @DisplayName("与 JDK 排序结果一致，含 Integer.MIN_VALUE 与 MAX_VALUE")
    void shouldSortLikeJdkIncludingExtremes() {
        SortAssertions.assertSortsLikeJdk(RadixSort::sort, SortAssertions.wideRangeInputs());
    }

    @Test
    @DisplayName("负数与正数混合排序（验证符号位翻转）")
    void shouldSortNegativeNumbers() {
        int[] data = {-5, 3, -100, 0, 22, -1, 7};
        int[] expected = data.clone();
        Arrays.sort(expected);
        RadixSort.sort(data);
        assertArrayEquals(expected, data);
    }

    @Test
    @DisplayName("跨越多个字节分桶的大数值")
    void shouldSortLargeValues() {
        int[] data = {1_000_000_000, 16_777_216, 65_536, 256, 1, 0, -256, -65_536};
        int[] expected = data.clone();
        Arrays.sort(expected);
        RadixSort.sort(data);
        assertArrayEquals(expected, data);
    }

    @Test
    @DisplayName("空数组与单元素数组")
    void shouldHandleTrivialInput() {
        int[] empty = {};
        RadixSort.sort(empty);
        assertArrayEquals(new int[0], empty);

        int[] single = {Integer.MIN_VALUE};
        RadixSort.sort(single);
        assertArrayEquals(new int[]{Integer.MIN_VALUE}, single);
    }
}
