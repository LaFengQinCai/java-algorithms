package com.xy.algorithm.greedy;

/**
 * 跳跃游戏模型：维护「当前能到达的最远位置」，边走边更新。
 *
 * <p>两个问题的贪心思路一致，但目标不同：
 * <ul>
 *   <li><b>能否到达</b>：一次遍历，只要当前下标没超过可达范围就继续推进。</li>
 *   <li><b>最少跳几次</b>：要额外记录「当前这一跳的覆盖边界」，走到边界时必须再跳一次，
 *       跳完后边界更新为这一层能到的最远处——本质是 BFS 的层数，但用 O(1) 空间实现。</li>
 * </ul>
 *
 * <p>为什么贪心是对的：每多走一步都能看到更远的可达范围，所以「在当前位置尽量往远看」
 * 不会比任何其他策略差。复杂度 O(n)。
 */
public final class JumpGameModels {

    private JumpGameModels() {
    }

    /**
     * 能否从第一个下标跳到最后一个下标。
     *
     * @param nums 每个位置能跳的最大步数，非负
     * @return 可以到达返回 {@code true}
     * @throws IllegalArgumentException 数组为空时抛出
     */
    public static boolean canJump(int[] nums) {
        if (nums.length == 0) {
            throw new IllegalArgumentException("数组不能为空");
        }
        int reachable = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > reachable) {
                return false;
            }
            reachable = Math.max(reachable, i + nums[i]);
            if (reachable >= nums.length - 1) {
                return true;
            }
        }
        return true;
    }

    /**
     * 到达最后一个下标的最少跳跃次数（保证一定可达）。
     *
     * @param nums 每个位置能跳的最大步数，非负
     * @return 最少跳跃次数
     * @throws IllegalArgumentException 数组为空时抛出
     */
    public static int minJumps(int[] nums) {
        if (nums.length == 0) {
            throw new IllegalArgumentException("数组不能为空");
        }
        int length = nums.length;
        if (length == 1) {
            return 0;
        }
        int jumps = 0;
        int currentLevelEnd = 0;
        int farthest = 0;
        for (int i = 0; i < length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentLevelEnd) {
                jumps++;
                currentLevelEnd = farthest;
                if (currentLevelEnd >= length - 1) {
                    break;
                }
            }
        }
        return jumps;
    }
}
