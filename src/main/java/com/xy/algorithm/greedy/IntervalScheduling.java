package com.xy.algorithm.greedy;

import java.util.Arrays;
import java.util.Comparator;

/**
 * 区间调度：给定一批区间，选出最多数量两两不重叠的区间。
 *
 * <p>这是贪心算法最经典的模型，结论也很反直觉：<b>按右端点升序</b>排序，然后依次选取
 * 「起点不早于上一个选中区间终点」的区间，就能得到最优解。
 *
 * <p>为什么不是按左端点或按长度排序？因为真正决定「后面还能塞多少」的是<b>结束时间</b>：
 * 越早结束，剩余空间越大。按右端点排序正是让每一步都为后续留出最大余地。
 *
 * <p>严格的证明用<b>交换论证</b>：假设最优解第一个区间是 A（右端点比贪心选的区间 G 更晚），
 * 把 A 换成 G 一定不会更差——G 结束得更早，不会影响后续任何区间。重复这个过程，
 * 最优解可以被逐项换成贪心解，所以贪心解也是最优解。
 *
 * <p>复杂度：排序 O(n log n)，扫描 O(n)。
 *
 * <p>区间约定为 {@code [start, end]}，并认为 {@code 前一个 end <= 后一个 start} 时两者不重叠。
 */
public final class IntervalScheduling {

    private IntervalScheduling() {
    }

    /**
     * 最多能选出多少个互不重叠的区间。
     *
     * @param intervals 区间数组，每个元素为 {@code {start, end}}
     * @return 最多可选数量
     * @throws IllegalArgumentException 区间格式非法（长度不是 2，或 start > end）时抛出
     */
    public static int maxNonOverlapping(int[][] intervals) {
        validate(intervals);
        if (intervals.length == 0) {
            return 0;
        }
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, Comparator.<int[]>comparingInt(interval -> interval[1])
                .thenComparingInt(interval -> interval[0]));

        int count = 1;
        int lastEnd = sorted[0][1];
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] >= lastEnd) {
                count++;
                lastEnd = sorted[i][1];
            }
        }
        return count;
    }

    /**
     * 最少要删掉多少个区间，剩下的才能互不重叠。
     *
     * @param intervals 区间数组
     * @return 最少删除数量
     */
    public static int minRemovals(int[][] intervals) {
        return intervals.length - maxNonOverlapping(intervals);
    }

    /**
     * 能否同时参加所有会议（即所有区间两两不重叠）。
     *
     * @param intervals 区间数组
     * @return 全部不冲突返回 {@code true}
     */
    public static boolean canAttendAll(int[][] intervals) {
        return maxNonOverlapping(intervals) == intervals.length;
    }

    private static void validate(int[][] intervals) {
        for (int[] interval : intervals) {
            if (interval == null || interval.length != 2) {
                throw new IllegalArgumentException("每个区间必须恰好包含 start 与 end 两个值");
            }
            if (interval[0] > interval[1]) {
                throw new IllegalArgumentException("区间起点不能晚于终点: ["
                        + interval[0] + ", " + interval[1] + "]");
            }
        }
    }
}
