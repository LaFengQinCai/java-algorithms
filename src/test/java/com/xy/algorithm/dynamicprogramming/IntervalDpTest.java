package com.xy.algorithm.dynamicprogramming;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link IntervalDp} 的单元测试。
 */
@DisplayName("IntervalDp 区间动态规划")
class IntervalDpTest {

    @Test
    @DisplayName("最长回文子序列（可不连续）")
    void shouldComputeLongestPalindromeSubseq() {
        assertEquals(4, IntervalDp.longestPalindromeSubseq("bbbab"));
        assertEquals(2, IntervalDp.longestPalindromeSubseq("cbbd"));
        assertEquals(1, IntervalDp.longestPalindromeSubseq("a"));
        assertEquals(0, IntervalDp.longestPalindromeSubseq(""));
        assertEquals(5, IntervalDp.longestPalindromeSubseq("abcba"));
        assertEquals(3, IntervalDp.longestPalindromeSubseq("abca"), "a b c a 里取 a + a 不如 a b a");
    }

    @Test
    @DisplayName("最长回文子串（必须连续）")
    void shouldComputeLongestPalindrome() {
        String result = IntervalDp.longestPalindrome("babad");
        assertEquals(3, result.length());
        assertTrue(isPalindrome(result), result + " 不是回文");

        assertEquals("bb", IntervalDp.longestPalindrome("cbbd"));
        assertEquals("a", IntervalDp.longestPalindrome("a"));
        assertEquals("", IntervalDp.longestPalindrome(""));
        assertEquals("aaaa", IntervalDp.longestPalindrome("aaaa"));
        assertEquals("aba", IntervalDp.longestPalindrome("aba"));
    }

    @Test
    @DisplayName("石子合并的最小总代价")
    void shouldComputeMinMergeCost() {
        assertEquals(19, IntervalDp.minMergeCost(new int[]{1, 2, 3, 4}));
        assertEquals(3, IntervalDp.minMergeCost(new int[]{1, 2}));
        assertEquals(0, IntervalDp.minMergeCost(new int[]{5}));
        assertEquals(0, IntervalDp.minMergeCost(new int[0]));
        // 最优：1+2=3，3+3=6，4+5=9，6+9=15，累计 3+6+9+15 = 33
        assertEquals(33, IntervalDp.minMergeCost(new int[]{1, 2, 3, 4, 5}));
    }

    private static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
