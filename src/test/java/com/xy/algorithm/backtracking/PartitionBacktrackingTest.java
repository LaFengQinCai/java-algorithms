package com.xy.algorithm.backtracking;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link PartitionBacktracking} 的单元测试。
 */
@DisplayName("PartitionBacktracking 切割回溯")
class PartitionBacktrackingTest {

    @Test
    @DisplayName("回文分割：所有切法都合法")
    void shouldPartitionPalindrome() {
        List<List<String>> result = PartitionBacktracking.partition("aab");
        assertEquals(2, result.size());
        assertTrue(result.contains(List.of("a", "a", "b")));
        assertTrue(result.contains(List.of("aa", "b")));
    }

    @Test
    @DisplayName("回文分割：单字符、全同字符、无法再切")
    void shouldPartitionEdgeCases() {
        assertEquals(List.of(List.of("a")), PartitionBacktracking.partition("a"));
        assertEquals(2, PartitionBacktracking.partition("aa").size());
        assertEquals(2, PartitionBacktracking.partition("aba").size());
        assertEquals(1, PartitionBacktracking.partition("abc").size(), "只能逐个字符切");
    }

    @Test
    @DisplayName("回文分割：空字符串得到一个空方案")
    void shouldHandleEmptyString() {
        List<List<String>> result = PartitionBacktracking.partition("");
        assertEquals(1, result.size());
        assertTrue(result.get(0).isEmpty());
    }

    @Test
    @DisplayName("复原 IP：全部合法切法")
    void shouldRestoreIpAddresses() {
        List<String> result = PartitionBacktracking.restoreIpAddresses("25525511135");
        assertEquals(2, result.size());
        assertTrue(result.contains("255.255.11.135"));
        assertTrue(result.contains("255.255.111.35"));
    }

    @Test
    @DisplayName("复原 IP：前导零与边界值")
    void shouldHandleZeroAndBoundaries() {
        assertEquals(List.of("0.0.0.0"), PartitionBacktracking.restoreIpAddresses("0000"));
        assertEquals(List.of("1.1.1.1"), PartitionBacktracking.restoreIpAddresses("1111"));
        assertEquals(5, PartitionBacktracking.restoreIpAddresses("101023").size());
        assertTrue(PartitionBacktracking.restoreIpAddresses("1111111111111").isEmpty());
        assertTrue(PartitionBacktracking.restoreIpAddresses("123").isEmpty(), "不足 4 段");
    }

    @Test
    @DisplayName("复原 IP：非数字字符抛 IllegalArgumentException")
    void shouldRejectNonDigit() {
        assertThrows(IllegalArgumentException.class,
                () -> PartitionBacktracking.restoreIpAddresses("1.1.1.1"));
        assertThrows(IllegalArgumentException.class,
                () -> PartitionBacktracking.restoreIpAddresses("12a4"));
    }
}
