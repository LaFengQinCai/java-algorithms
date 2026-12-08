package com.xy.algorithm.dynamicprogramming;

/**
 * 背包问题。
 *
 * <p>背包是 DP 里最成体系的一类：状态「容量」维度上的转移，一维数组就能写，
 * 但<b>遍历方向</b>决定了物品能被用几次——这是最容易记混的地方：
 * <ul>
 *   <li><b>0-1 背包</b>：每件物品最多用一次。容量必须<b>从大到小</b>遍历。
 *       倒序保证更新 {@code dp[c]} 时用到的 {@code dp[c - w]} 还是「上一件物品」的状态，
 *       不会被本件物品重复使用。</li>
 *   <li><b>完全背包</b>：每件物品可用无限次。容量<b>从小到大</b>遍历，
 *       这样 {@code dp[c - w]} 已经包含本件物品，天然允许重复使用。</li>
 * </ul>
 *
 * <p>两个方向只差一个符号，但要理解背后的原因，否则换个题型就写不对。
 */
public final class Knapsack {

    private Knapsack() {
    }

    /**
     * 0-1 背包：容量有限，每件物品取或不取，最大化价值。
     *
     * @param weights  每件物品的重量
     * @param values   每件物品的价值
     * @param capacity 背包容量
     * @return 最大总价值
     * @throws IllegalArgumentException 数组长度不一致或容量为负时抛出
     */
    public static int knapsack01(int[] weights, int[] values, int capacity) {
        checkArguments(weights, values, capacity);
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < weights.length; i++) {
            // 倒序：保证 dp[c - weight] 是本件物品之前的状态
            for (int c = capacity; c >= weights[i]; c--) {
                dp[c] = Math.max(dp[c], dp[c - weights[i]] + values[i]);
            }
        }
        return dp[capacity];
    }

    /**
     * 完全背包：每件物品可取无限次。
     *
     * @param weights  每件物品的重量
     * @param values   每件物品的价值
     * @param capacity 背包容量
     * @return 最大总价值
     */
    public static int completeKnapsack(int[] weights, int[] values, int capacity) {
        checkArguments(weights, values, capacity);
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < weights.length; i++) {
            // 正序：dp[c - weight] 已经可能包含本件物品
            for (int c = weights[i]; c <= capacity; c++) {
                dp[c] = Math.max(dp[c], dp[c - weights[i]] + values[i]);
            }
        }
        return dp[capacity];
    }

    /**
     * 分割等和子集：能否把数组分成两个和相等的子集。
     *
     * <p>等价于 0-1 背包：目标容量为总和的一半，问能不能恰好装满。
     * 总和是奇数直接排除。
     *
     * @param nums 正整数数组
     * @return 可以分割返回 {@code true}
     */
    public static boolean canPartition(int[] nums) {
        int total = 0;
        for (int value : nums) {
            total += value;
        }
        if ((total & 1) == 1) {
            return false;
        }
        int target = total / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int value : nums) {
            for (int c = target; c >= value; c--) {
                dp[c] = dp[c] || dp[c - value];
            }
        }
        return dp[target];
    }

    private static void checkArguments(int[] weights, int[] values, int capacity) {
        if (weights.length != values.length) {
            throw new IllegalArgumentException("重量与价值数组长度必须一致");
        }
        if (capacity < 0) {
            throw new IllegalArgumentException("容量不能为负: " + capacity);
        }
    }
}
