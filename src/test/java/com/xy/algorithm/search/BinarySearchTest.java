package com.xy.algorithm.search;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * {@link BinarySearch} 的单元测试。
 */
@DisplayName("BinarySearch 二分查找三种模板")
class BinarySearchTest {

    private static final int[] WITH_DUPLICATES = {1, 2, 2, 2, 3, 5, 8};

    @Test
    @DisplayName("闭区间模板：找到返回下标，找不到返回 -1")
    void shouldSearchExactValue() {
        assertEquals(0, BinarySearch.search(WITH_DUPLICATES, 1));
        assertEquals(4, BinarySearch.search(WITH_DUPLICATES, 3));
        assertEquals(6, BinarySearch.search(WITH_DUPLICATES, 8));
        assertEquals(-1, BinarySearch.search(WITH_DUPLICATES, 4));
        assertEquals(-1, BinarySearch.search(WITH_DUPLICATES, 100));
        assertEquals(-1, BinarySearch.search(new int[0], 1));
        assertEquals(0, BinarySearch.search(new int[]{7}, 7));
        assertEquals(-1, BinarySearch.search(new int[]{7}, 8));
    }

    @Test
    @DisplayName("下界：第一个大于等于 target 的位置")
    void shouldFindLowerBound() {
        assertEquals(1, BinarySearch.lowerBound(WITH_DUPLICATES, 2));
        assertEquals(4, BinarySearch.lowerBound(WITH_DUPLICATES, 3));
        assertEquals(3, BinarySearch.lowerBound(WITH_DUPLICATES, 2 + 1) - 1, "3 前面是三个 2");
        assertEquals(7, BinarySearch.lowerBound(WITH_DUPLICATES, 9), "全部小于 target 时返回 length");
        assertEquals(0, BinarySearch.lowerBound(WITH_DUPLICATES, 0));
    }

    @Test
    @DisplayName("上界：第一个严格大于 target 的位置")
    void shouldFindUpperBound() {
        assertEquals(4, BinarySearch.upperBound(WITH_DUPLICATES, 2), "三个 2 落在 [1,4)");
        assertEquals(5, BinarySearch.upperBound(WITH_DUPLICATES, 3));
        assertEquals(7, BinarySearch.upperBound(WITH_DUPLICATES, 9));
        assertEquals(0, BinarySearch.upperBound(WITH_DUPLICATES, 0));
    }

    @Test
    @DisplayName("第一次与最后一次出现的下标")
    void shouldFindFirstAndLastIndex() {
        assertEquals(1, BinarySearch.firstIndex(WITH_DUPLICATES, 2));
        assertEquals(3, BinarySearch.lastIndex(WITH_DUPLICATES, 2));
        assertEquals(-1, BinarySearch.firstIndex(WITH_DUPLICATES, 4));
        assertEquals(-1, BinarySearch.lastIndex(WITH_DUPLICATES, 4));
        assertEquals(0, BinarySearch.firstIndex(new int[]{5}, 5));
        assertEquals(0, BinarySearch.lastIndex(new int[]{5}, 5));
    }

    @Test
    @DisplayName("区间查询：存在返回首末下标，不存在返回 {-1, -1}")
    void shouldReturnFirstAndLastAsPair() {
        assertArrayEquals(new int[]{1, 3}, BinarySearch.firstAndLast(WITH_DUPLICATES, 2));
        assertArrayEquals(new int[]{5, 5}, BinarySearch.firstAndLast(WITH_DUPLICATES, 5));
        assertArrayEquals(new int[]{-1, -1}, BinarySearch.firstAndLast(WITH_DUPLICATES, 4));
    }

    @Test
    @DisplayName("用上下界相减统计出现次数")
    void shouldCountOccurrences() {
        assertEquals(3, BinarySearch.countOccurrences(WITH_DUPLICATES, 2));
        assertEquals(1, BinarySearch.countOccurrences(WITH_DUPLICATES, 8));
        assertEquals(0, BinarySearch.countOccurrences(WITH_DUPLICATES, 4));
    }

    @Test
    @DisplayName("大数组中二分依然正确（验证 mid 计算不溢出）")
    void shouldWorkOnLargeArray() {
        int size = 20_000;
        int[] data = new int[size];
        for (int i = 0; i < size; i++) {
            data[i] = i * 2;
        }
        assertEquals(9_999, BinarySearch.search(data, 19_998));
        assertEquals(-1, BinarySearch.search(data, 19_999));
        assertEquals(size, BinarySearch.lowerBound(data, 1_000_000));
        assertEquals(0, BinarySearch.lowerBound(data, -1));
    }
}
