package com.xy.algorithm.greedy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link IntervalScheduling} 的单元测试。
 */
@DisplayName("IntervalScheduling 区间调度")
class IntervalSchedulingTest {

    @Test
    @DisplayName("按右端点排序能选出最多不重叠区间")
    void shouldPickMaxNonOverlapping() {
        int[][] intervals = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};
        assertEquals(3, IntervalScheduling.maxNonOverlapping(intervals));
    }

    @Test
    @DisplayName("全部重叠时只能选一个")
    void shouldPickOneWhenAllOverlap() {
        int[][] intervals = {{1, 5}, {2, 6}, {3, 7}};
        assertEquals(1, IntervalScheduling.maxNonOverlapping(intervals));
    }

    @Test
    @DisplayName("空数组与单区间")
    void shouldHandleEdgeCases() {
        assertEquals(0, IntervalScheduling.maxNonOverlapping(new int[0][]));
        assertEquals(1, IntervalScheduling.maxNonOverlapping(new int[][]{{4, 9}}));
    }

    @Test
    @DisplayName("首尾相接算不重叠")
    void shouldTreatTouchingIntervalsAsCompatible() {
        int[][] intervals = {{1, 2}, {2, 3}, {3, 4}};
        assertEquals(3, IntervalScheduling.maxNonOverlapping(intervals));
        assertTrue(IntervalScheduling.canAttendAll(intervals));
    }

    @Test
    @DisplayName("最少删除数量 = 总数 - 最大可选数")
    void shouldComputeMinRemovals() {
        int[][] intervals = {{1, 2}, {1, 2}, {1, 2}};
        assertEquals(2, IntervalScheduling.minRemovals(intervals));
        assertEquals(0, IntervalScheduling.minRemovals(new int[][]{{1, 2}, {3, 4}}));
    }

    @Test
    @DisplayName("能否参加全部会议")
    void shouldCheckCanAttendAll() {
        assertTrue(IntervalScheduling.canAttendAll(new int[][]{{1, 2}, {2, 3}, {4, 5}}));
        assertFalse(IntervalScheduling.canAttendAll(new int[][]{{1, 2}, {1, 3}}));
        assertTrue(IntervalScheduling.canAttendAll(new int[0][]));
    }

    @Test
    @DisplayName("非法区间抛 IllegalArgumentException")
    void shouldRejectInvalidIntervals() {
        assertThrows(IllegalArgumentException.class,
                () -> IntervalScheduling.maxNonOverlapping(new int[][]{{5, 1}}));
        assertThrows(IllegalArgumentException.class,
                () -> IntervalScheduling.maxNonOverlapping(new int[][]{{1, 2, 3}}));
    }
}
