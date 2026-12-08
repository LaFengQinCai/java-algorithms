package com.xy.algorithm.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 回溯的三种基本模型：子集、排列、组合。
 *
 * <p>回溯的统一骨架只有三步，写成递归就是：
 * <pre>
 * void backtrack(状态) {
 *     if (到达终点) { 记录结果; return; }
 *     for (每个候选) {
 *         做出选择;
 *         backtrack(新状态);
 *         撤销选择;          // 这一步是「回溯」名字的由来
 *     }
 * }
 * </pre>
 *
 * <p>三种模型的区别只在「候选怎么枚举」：
 * <ul>
 *   <li><b>子集</b>：从 {@code start} 往后取，每个位置「取或不取」，所以每个节点都是一个答案。</li>
 *   <li><b>排列</b>：每个位置可以放任何一个没用过的元素，用 {@code used[]} 标记，
 *       所以只有在「用满所有元素」时才是答案。</li>
 *   <li><b>组合</b>：和子集同一套 {@code start} 枚举，但加了「和为 target」的剪枝与终止条件。</li>
 * </ul>
 *
 * <p><b>去重</b>是这类题最容易错的地方：数组里有重复元素时，先排序，
 * 然后在循环里跳过 {@code i > start && nums[i] == nums[i - 1]}。
 * 含义是「同一层不选相同值的元素」，而不是「同一路径不能有相同值」。
 */
public final class BacktrackingBasics {

    private BacktrackingBasics() {
    }

    /**
     * 全部子集（元素互不相同）。
     *
     * @param nums 互不相同的整数数组
     * @return 所有子集，含空集
     */
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        collectSubsets(nums, 0, new ArrayList<>(), result);
        return result;
    }

    /**
     * 全部子集（元素可能重复），结果不含重复子集。
     *
     * @param nums 可能含重复元素的整数数组
     * @return 所有不重复的子集
     */
    public static List<List<Integer>> subsetsWithDuplicates(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        List<List<Integer>> result = new ArrayList<>();
        collectSubsetsWithDuplicates(sorted, 0, new ArrayList<>(), result);
        return result;
    }

    /**
     * 全排列（元素互不相同）。
     *
     * @param nums 互不相同的整数数组
     * @return 所有排列
     */
    public static List<List<Integer>> permutations(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        collectPermutations(nums, used, new ArrayList<>(), result);
        return result;
    }

    /**
     * 组合总和：从 candidates 中任取（同一个数可重复取），使和等于 target。
     *
     * @param candidates 正整数数组（可含重复值，结果会去重）
     * @param target     目标和
     * @return 所有组合
     */
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        int[] sorted = candidates.clone();
        Arrays.sort(sorted);
        List<List<Integer>> result = new ArrayList<>();
        collectCombinations(sorted, target, 0, new ArrayList<>(), result);
        return result;
    }

    private static void collectSubsets(int[] nums, int start, List<Integer> path, List<List<Integer>> result) {
        result.add(new ArrayList<>(path));
        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            collectSubsets(nums, i + 1, path, result);
            path.remove(path.size() - 1);
        }
    }

    private static void collectSubsetsWithDuplicates(int[] sorted, int start, List<Integer> path,
                                                     List<List<Integer>> result) {
        result.add(new ArrayList<>(path));
        for (int i = start; i < sorted.length; i++) {
            // 同一层跳过相同值，避免产生重复子集
            if (i > start && sorted[i] == sorted[i - 1]) {
                continue;
            }
            path.add(sorted[i]);
            collectSubsetsWithDuplicates(sorted, i + 1, path, result);
            path.remove(path.size() - 1);
        }
    }

    private static void collectPermutations(int[] nums, boolean[] used, List<Integer> path,
                                            List<List<Integer>> result) {
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            used[i] = true;
            path.add(nums[i]);
            collectPermutations(nums, used, path, result);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

    private static void collectCombinations(int[] sorted, int remaining, int start, List<Integer> path,
                                            List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < sorted.length; i++) {
            if (sorted[i] > remaining) {
                break;
            }
            if (i > start && sorted[i] == sorted[i - 1]) {
                continue;
            }
            path.add(sorted[i]);
            // 传 i 而不是 i + 1，表示同一个数可以重复使用
            collectCombinations(sorted, remaining - sorted[i], i, path, result);
            path.remove(path.size() - 1);
        }
    }
}
