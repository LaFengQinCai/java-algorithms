package com.xy.algorithm.greedy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * {@link GreedyPatterns} 的单元测试。
 */
@DisplayName("GreedyPatterns 排序 + 贪心")
class GreedyPatternsTest {

    @Test
    @DisplayName("分发饼干：小饼干先满足小胃口")
    void shouldFeedChildren() {
        assertEquals(1, GreedyPatterns.findContentChildren(new int[]{1, 2, 3}, new int[]{1, 1}));
        assertEquals(2, GreedyPatterns.findContentChildren(new int[]{1, 2}, new int[]{1, 2, 3}));
        assertEquals(0, GreedyPatterns.findContentChildren(new int[]{2}, new int[]{1}));
        assertEquals(0, GreedyPatterns.findContentChildren(new int[0], new int[]{1}));
        assertEquals(3, GreedyPatterns.findContentChildren(
                new int[]{1, 2, 3}, new int[]{1, 2, 3}));
    }

    @Test
    @DisplayName("划分字母区间")
    void shouldPartitionLabels() {
        assertEquals(List.of(9, 7, 8),
                GreedyPatterns.partitionLabels("ababcbacadefegdehijhklij"));
        assertEquals(List.of(1, 1, 1), GreedyPatterns.partitionLabels("abc"));
        assertEquals(List.of(1), GreedyPatterns.partitionLabels("a"));
        assertEquals(List.of(10), GreedyPatterns.partitionLabels("eccbbbbdec"));
        assertEquals(List.of(), GreedyPatterns.partitionLabels(""));
    }

    @Test
    @DisplayName("划分字母区间：非小写字母抛异常")
    void shouldRejectInvalidLetter() {
        assertThrows(IllegalArgumentException.class, () -> GreedyPatterns.partitionLabels("abC"));
    }

    @Test
    @DisplayName("分发糖果：双向贪心")
    void shouldDistributeCandy() {
        assertEquals(5, GreedyPatterns.candy(new int[]{1, 0, 2}));
        assertEquals(4, GreedyPatterns.candy(new int[]{1, 2, 2}));
        assertEquals(1, GreedyPatterns.candy(new int[]{5}));
        assertEquals(0, GreedyPatterns.candy(new int[0]));
        assertEquals(7, GreedyPatterns.candy(new int[]{1, 3, 2, 2, 1}));
    }

    @Test
    @DisplayName("分发糖果：严格递增序列的糖果数等于长度累加")
    void shouldGiveIncreasingCandies() {
        assertEquals(1 + 2 + 3 + 4, GreedyPatterns.candy(new int[]{1, 2, 3, 4}));
        assertEquals(1 + 2 + 3 + 4, GreedyPatterns.candy(new int[]{4, 3, 2, 1}));
    }
}
