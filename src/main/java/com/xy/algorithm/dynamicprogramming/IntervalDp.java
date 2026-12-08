package com.xy.algorithm.dynamicprogramming;

/**
 * 区间动态规划：状态由「区间的左右端点」两个维度决定。
 *
 * <p>统一套路：
 * <ol>
 *   <li>状态 {@code dp[i][j]} 表示区间 {@code [i, j]} 上的答案。</li>
 *   <li>按<b>区间长度从小到大</b>枚举，保证求解长区间时所有子区间都已算好。</li>
 *   <li>转移分两类：<b>两端比较</b>（回文类）或<b>枚举分割点取最优</b>（合并类）。</li>
 * </ol>
 *
 * <p>复杂度一般是 O(n²)（只枚举端点）或 O(n³)（还要枚举分割点）。
 */
public final class IntervalDp {

    private IntervalDp() {
    }

    /**
     * 最长回文子序列长度（子序列可以不连续）。
     *
     * <p>转移：若 {@code s[i] == s[j]}，则 {@code dp[i][j] = dp[i+1][j-1] + 2}；
     * 否则 {@code dp[i][j] = max(dp[i+1][j], dp[i][j-1])}。
     *
     * @param s 字符串
     * @return 最长回文子序列长度
     */
    public static int longestPalindromeSubseq(String s) {
        int n = s.length();
        if (n < 2) {
            return n;
        }
        int[][] dp = new int[n][n];
        for (int i = n - 1; i >= 0; i--) {
            dp[i][i] = 1;
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = dp[i + 1][j - 1] + 2;
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[0][n - 1];
    }

    /**
     * 最长回文子串（连续）。
     *
     * <p>用区间 DP 判定每个 {@code [i, j]} 是否回文：
     * {@code s[i] == s[j]} 且（长度不超过 2 或 {@code [i+1, j-1]} 也是回文）。
     * 枚举顺序是 i 从右往左、j 从左往右，保证 {@code dp[i+1][j-1]} 先算出来。
     *
     * @param s 字符串
     * @return 最长回文子串；空字符串返回空串
     */
    public static String longestPalindrome(String s) {
        int n = s.length();
        if (n < 2) {
            return s;
        }
        boolean[][] isPalindrome = new boolean[n][n];
        int bestStart = 0;
        int bestLength = 1;
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j) && (j - i <= 1 || isPalindrome[i + 1][j - 1])) {
                    isPalindrome[i][j] = true;
                    if (j - i + 1 > bestLength) {
                        bestLength = j - i + 1;
                        bestStart = i;
                    }
                }
            }
        }
        return s.substring(bestStart, bestStart + bestLength);
    }

    /**
     * 石子合并的最小总代价：每次只能合并相邻两堆，代价为两堆之和。
     *
     * <p>这是「枚举分割点」型区间 DP 的典型：
     * {@code dp[i][j] = min(dp[i][k] + dp[k+1][j]) + sum(i..j)}。
     * 区间和用前缀和 O(1) 取出，否则整体会多一个 O(n) 的因子。
     *
     * @param stones 每堆石子数
     * @return 最小总代价；不足两堆返回 0
     */
    public static int minMergeCost(int[] stones) {
        int n = stones.length;
        if (n < 2) {
            return 0;
        }
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stones[i];
        }
        int[][] dp = new int[n][n];
        for (int length = 2; length <= n; length++) {
            for (int i = 0; i + length - 1 < n; i++) {
                int j = i + length - 1;
                dp[i][j] = Integer.MAX_VALUE;
                int rangeSum = prefix[j + 1] - prefix[i];
                for (int k = i; k < j; k++) {
                    dp[i][j] = Math.min(dp[i][j], dp[i][k] + dp[k + 1][j] + rangeSum);
                }
            }
        }
        return dp[0][n - 1];
    }
}
