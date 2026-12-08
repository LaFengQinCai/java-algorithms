package com.xy.algorithm.backtracking;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link BacktrackingBasics} 的单元测试。
 */
@DisplayName("BacktrackingBasics 子集 / 排列 / 组合")
class BacktrackingBasicsTest {

    @Test
    @DisplayName("子集：3 个元素共 2³ = 8 个子集")
    void shouldGenerateAllSubsets() {
        List<List<Integer>> subsets = BacktrackingBasics.subsets(new int[]{1, 2, 3});
        assertEquals(8, subsets.size());
        assertTrue(subsets.contains(List.of()), "必须包含空集");
        assertTrue(subsets.contains(List.of(1, 2, 3)));
        assertTrue(subsets.contains(List.of(1, 3)));
    }

    @Test
    @DisplayName("子集：空数组只有一个空子集")
    void shouldHandleEmptySubsets() {
        List<List<Integer>> subsets = BacktrackingBasics.subsets(new int[0]);
        assertEquals(1, subsets.size());
        assertEquals(List.of(), subsets.get(0));
    }

    @Test
    @DisplayName("含重复元素的子集：去重后共 6 个")
    void shouldDeduplicateSubsets() {
        List<List<Integer>> subsets = BacktrackingBasics.subsetsWithDuplicates(new int[]{1, 2, 2});
        assertEquals(6, subsets.size());
        assertTrue(subsets.contains(List.of()));
        assertTrue(subsets.contains(List.of(2)));
        assertTrue(subsets.contains(List.of(2, 2)));
        assertTrue(subsets.contains(List.of(1, 2, 2)));
    }

    @Test
    @DisplayName("全排列：3 个元素共 6 种")
    void shouldGeneratePermutations() {
        List<List<Integer>> permutations = BacktrackingBasics.permutations(new int[]{1, 2, 3});
        assertEquals(6, permutations.size());
        assertTrue(permutations.contains(List.of(1, 2, 3)));
        assertTrue(permutations.contains(List.of(3, 2, 1)));
        assertTrue(permutations.contains(List.of(2, 1, 3)));
    }

    @Test
    @DisplayName("全排列：单元素与空数组")
    void shouldHandleTrivialPermutations() {
        assertEquals(1, BacktrackingBasics.permutations(new int[]{7}).size());
        assertEquals(1, BacktrackingBasics.permutations(new int[0]).size());
    }

    @Test
    @DisplayName("组合总和：同一个数可重复取")
    void shouldSolveCombinationSum() {
        List<List<Integer>> result = BacktrackingBasics.combinationSum(new int[]{2, 3, 6, 7}, 7);
        assertEquals(2, result.size());
        assertTrue(result.contains(List.of(2, 2, 3)));
        assertTrue(result.contains(List.of(7)));

        List<List<Integer>> second = BacktrackingBasics.combinationSum(new int[]{2, 3, 5}, 8);
        assertEquals(3, second.size());
        assertTrue(second.contains(List.of(2, 2, 2, 2)));
        assertTrue(second.contains(List.of(2, 3, 3)));
        assertTrue(second.contains(List.of(3, 5)));
    }

    @Test
    @DisplayName("组合总和：无解时返回空列表")
    void shouldReturnEmptyWhenNoCombination() {
        assertTrue(BacktrackingBasics.combinationSum(new int[]{2}, 1).isEmpty());
    }

    @Test
    @DisplayName("组合总和：候选含重复值时结果去重")
    void shouldDeduplicateCombinationSum() {
        List<List<Integer>> result = BacktrackingBasics.combinationSum(new int[]{2, 2, 3}, 4);
        assertEquals(1, result.size());
        assertEquals(List.of(2, 2), result.get(0));
    }
}
