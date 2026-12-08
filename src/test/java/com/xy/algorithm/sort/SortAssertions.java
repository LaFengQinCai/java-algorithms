package com.xy.algorithm.sort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * 排序测试的公共断言。各排序实现的测试都调用它，避免每个类重复写一遍用例清单。
 */
final class SortAssertions {

    /** 排序函数式接口，便于把静态方法当参数传。 */
    @FunctionalInterface
    interface Sorter {

        void sort(int[] data);
    }

    private SortAssertions() {
    }

    /**
     * 与 JDK 排序结果对拍。
     *
     * @param sorter 待验证的排序实现
     */
    static void assertSortsLikeJdk(Sorter sorter) {
        assertSortsLikeJdk(sorter, commonInputs());
    }

    /**
     * 与 JDK 排序结果对拍，允许指定输入集。
     *
     * @param sorter 待验证的排序实现
     * @param inputs 输入集
     */
    static void assertSortsLikeJdk(Sorter sorter, List<int[]> inputs) {
        for (int[] input : inputs) {
            int[] expected = input.clone();
            Arrays.sort(expected);
            int[] actual = input.clone();
            sorter.sort(actual);
            assertArrayEquals(expected, actual, "输入: " + Arrays.toString(input));
        }
    }

    /**
     * 常规输入：空、单元素、已有序、逆序、全相同、含负数、小随机、大随机。
     *
     * @return 输入集
     */
    static List<int[]> commonInputs() {
        List<int[]> inputs = new ArrayList<>();
        inputs.add(new int[0]);
        inputs.add(new int[]{1});
        inputs.add(new int[]{2, 1});
        inputs.add(new int[]{1, 2});
        inputs.add(new int[]{3, 1, 2});
        inputs.add(new int[]{5, 4, 3, 2, 1});
        inputs.add(new int[]{1, 2, 3, 4, 5});
        inputs.add(new int[]{7, 7, 7, 7});
        inputs.add(new int[]{-3, 0, -1, 2, -5});
        inputs.add(new int[]{0, 0, 1, 0, 2, 0});
        inputs.add(randomArray(100, 50, 7L));
        inputs.add(randomArray(500, 100, 11L));
        return inputs;
    }

    /**
     * 宽值域输入，含 {@code Integer.MIN_VALUE} 与 {@code Integer.MAX_VALUE}。
     *
     * @return 输入集
     */
    static List<int[]> wideRangeInputs() {
        List<int[]> inputs = new ArrayList<>(commonInputs());
        inputs.add(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, 0, -1, 1});
        inputs.add(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE});
        return inputs;
    }

    private static int[] randomArray(int length, int bound, long seed) {
        Random random = new Random(seed);
        int[] data = new int[length];
        for (int i = 0; i < length; i++) {
            data[i] = random.nextInt(bound * 2) - bound;
        }
        return data;
    }
}
