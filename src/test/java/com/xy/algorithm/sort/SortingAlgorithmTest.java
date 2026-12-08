package com.xy.algorithm.sort;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link SortingAlgorithm} 与全部排序实现的交叉校验。
 */
@DisplayName("SortingAlgorithm 对照表与全算法对拍")
class SortingAlgorithmTest {

    @Test
    @DisplayName("对照表包含九种算法，元数据齐全")
    void shouldExposeAllAlgorithms() {
        assertEquals(9, SortingAlgorithm.values().length);
        for (SortingAlgorithm algorithm : SortingAlgorithm.values()) {
            assertNotNull(algorithm.displayName());
            assertNotNull(algorithm.bestCase());
            assertNotNull(algorithm.averageCase());
            assertNotNull(algorithm.worstCase());
            assertNotNull(algorithm.space());
            assertNotNull(algorithm.note());
        }
    }

    @Test
    @DisplayName("稳定性结论：冒泡 / 插入 / 归并 / 计数 / 基数稳定，其余不稳定")
    void shouldRecordStabilityCorrectly() {
        List<SortingAlgorithm> stable = List.of(
                SortingAlgorithm.BUBBLE,
                SortingAlgorithm.INSERTION,
                SortingAlgorithm.MERGE,
                SortingAlgorithm.COUNTING,
                SortingAlgorithm.RADIX);
        for (SortingAlgorithm algorithm : SortingAlgorithm.values()) {
            assertEquals(stable.contains(algorithm), algorithm.stable(),
                    algorithm.displayName() + " 的稳定性结论不对");
        }
    }

    @Test
    @DisplayName("只有堆排序同时满足原地且最坏 O(n log n)")
    void shouldIdentifyInPlaceWorstCaseAlgorithm() {
        assertTrue(SortingAlgorithm.HEAP.stable() == false);
        assertEquals("O(1)", SortingAlgorithm.HEAP.space());
        assertEquals("O(n log n)", SortingAlgorithm.HEAP.worstCase());

        for (SortingAlgorithm algorithm : SortingAlgorithm.values()) {
            if (algorithm != SortingAlgorithm.HEAP && algorithm.space().equals("O(1)")) {
                assertFalse(algorithm.worstCase().equals("O(n log n)") && !algorithm.stable(),
                        algorithm.displayName() + " 也是原地且最坏 O(n log n)，结论需要修正");
            }
        }
    }

    @Test
    @DisplayName("九种排序在同一批随机数据上结果全部一致")
    void shouldAgreeAcrossAllImplementations() {
        int[][] inputs = {
                {5, 3, 8, 1, 9, 2, 7, 4, 6},
                {-1, -100, 0, 100, 50, -50},
                {3, 3, 3, 1, 1, 2, 2},
                {1},
                {}
        };
        List<SortAssertions.Sorter> sorters = List.of(
                BasicSorts::bubbleSort,
                BasicSorts::selectionSort,
                BasicSorts::insertionSort,
                ShellSort::sort,
                MergeSort::sort,
                MergeSort::sortIterative,
                QuickSort::sort,
                HeapSort::sort,
                CountingSort::sort,
                RadixSort::sort);

        for (int[] input : inputs) {
            int[] expected = input.clone();
            Arrays.sort(expected);
            for (SortAssertions.Sorter sorter : sorters) {
                int[] actual = input.clone();
                sorter.sort(actual);
                assertArrayEquals(expected, actual, "输入: " + Arrays.toString(input));
            }
        }
    }
}
