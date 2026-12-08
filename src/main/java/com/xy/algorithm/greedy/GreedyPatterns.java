package com.xy.algorithm.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 三类常见的排序 + 贪心模型。
 *
 * <p>共同点：贪心策略本身很简单，难在<b>先排序</b>——排完序之后「局部最优」才等价于「全局最优」。
 *
 * <ul>
 *   <li><b>分配问题</b>：小的需求先用小的资源满足，避免浪费。</li>
 *   <li><b>划分字母区间</b>：先记录每个字母最后出现的位置，再边扫边扩展边界，
 *       边界一到就切一刀。</li>
 *   <li><b>分发糖果</b>：单趟遍历处理不了双向约束，所以从左到右、从右到左各扫一遍，
 *       两者取较大值——这是「双向贪心」的典型。</li>
 * </ul>
 */
public final class GreedyPatterns {

    private GreedyPatterns() {
    }

    /**
     * 分发饼干：每个孩子最多一块饼干，求最多能满足多少个孩子。
     *
     * @param children 每个孩子的胃口
     * @param cookies  每块饼干的大小
     * @return 被满足的孩子数量
     */
    public static int findContentChildren(int[] children, int[] cookies) {
        int[] sortedChildren = children.clone();
        int[] sortedCookies = cookies.clone();
        Arrays.sort(sortedChildren);
        Arrays.sort(sortedCookies);

        int child = 0;
        int cookie = 0;
        while (child < sortedChildren.length && cookie < sortedCookies.length) {
            if (sortedCookies[cookie] >= sortedChildren[child]) {
                child++;
            }
            cookie++;
        }
        return child;
    }

    /**
     * 划分字母区间：把字符串切成尽量多的片段，使同一字母只出现在一个片段里。
     *
     * @param s 只含小写字母的字符串
     * @return 每个片段的长度
     * @throws IllegalArgumentException 含非小写字母时抛出
     */
    public static List<Integer> partitionLabels(String s) {
        int[] lastIndex = new int[26];
        Arrays.fill(lastIndex, -1);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            checkLetter(c);
            lastIndex[c - 'a'] = i;
        }

        List<Integer> result = new ArrayList<>();
        int start = 0;
        int end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, lastIndex[s.charAt(i) - 'a']);
            if (i == end) {
                result.add(end - start + 1);
                start = i + 1;
            }
        }
        return result;
    }

    /**
     * 分发糖果：相邻且评分更高的孩子必须拿到更多糖果，求最少糖果总数。
     *
     * <p>每人至少 1 颗。左到右保证「比左邻居高」的约束，右到左保证「比右邻居高」的约束，
     * 取两轮结果的较大值才能同时满足。
     *
     * @param ratings 每个孩子的评分
     * @return 最少糖果总数
     */
    public static int candy(int[] ratings) {
        int length = ratings.length;
        if (length == 0) {
            return 0;
        }
        int[] candies = new int[length];
        Arrays.fill(candies, 1);

        for (int i = 1; i < length; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }
        for (int i = length - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }

        int total = 0;
        for (int candyCount : candies) {
            total += candyCount;
        }
        return total;
    }

    private static void checkLetter(char c) {
        if (c < 'a' || c > 'z') {
            throw new IllegalArgumentException("只支持小写英文字母，遇到: " + c);
        }
    }
}
