package com.xy.algorithm.dynamicprogramming;

import com.xy.datastructure.tree.TreeNode;

/**
 * 树形动态规划：状态挂在节点上，靠<b>后序遍历</b>把子树的信息汇总上来。
 *
 * <p>固定套路：
 * <ol>
 *   <li>定义「以某节点为根的子树」要往上传什么信息（返回值）。</li>
 *   <li>递归处理左右子树，拿到它们的返回值。</li>
 *   <li>在当前节点合并信息，更新全局答案。</li>
 *   <li>返回给父节点需要的那个量。</li>
 * </ol>
 *
 * <p>难点在「返回什么、全局答案怎么更新」往往不同：比如最大路径和返回的是
 * 「单边最优贡献」，而答案是「左 + 根 + 右」；打家劫舍返回的是两个状态（偷 / 不偷）。
 */
public final class TreeDp {

    private TreeDp() {
    }

    /**
     * 二叉树最大路径和：路径可从任意节点出发、到任意节点结束，至少含一个节点。
     *
     * <p>对每个节点，经过它的最大路径是 {@code node + 左子树最优 + 右子树最优}，
     * 但<b>返回给父节点</b>时只能选一条边，否则路径就分叉了。
     * 子树贡献为负时直接舍弃（记 0）。
     *
     * @param root 根节点
     * @return 最大路径和
     * @throws IllegalArgumentException 树为空时抛出
     */
    public static int maxPathSum(TreeNode root) {
        if (root == null) {
            throw new IllegalArgumentException("树不能为空");
        }
        int[] best = {Integer.MIN_VALUE};
        maxGain(root, best);
        return best[0];
    }

    /**
     * 打家劫舍 III：树上的相邻节点不能同时选，求最大金额。
     *
     * <p>每个节点返回两个值：{@code [0]} 抢当前节点的最大收益，{@code [1]} 不抢的。
     * 抢当前节点则两个直接子节点都不能抢；不抢当前节点则子节点可以抢也可以不抢，取较大者。
     *
     * @param root 根节点，可为 {@code null}
     * @return 最大金额
     */
    public static int robOnTree(TreeNode root) {
        int[] result = robDfs(root);
        return Math.max(result[0], result[1]);
    }

    /**
     * 二叉树的直径：任意两节点间最长路径的<b>边数</b>。
     *
     * <p>对每个节点，经过它的最长路径边数是「左子树高 + 右子树高」，用它更新全局最大值；
     * 返回给父节点的是自己的树高。
     *
     * @param root 根节点，可为 {@code null}
     * @return 直径（边数）
     */
    public static int diameterOfBinaryTree(TreeNode root) {
        int[] best = {0};
        height(root, best);
        return best[0];
    }

    private static int maxGain(TreeNode node, int[] best) {
        if (node == null) {
            return 0;
        }
        int leftGain = Math.max(0, maxGain(node.left, best));
        int rightGain = Math.max(0, maxGain(node.right, best));
        best[0] = Math.max(best[0], node.value + leftGain + rightGain);
        return node.value + Math.max(leftGain, rightGain);
    }

    private static int[] robDfs(TreeNode node) {
        if (node == null) {
            return new int[]{0, 0};
        }
        int[] left = robDfs(node.left);
        int[] right = robDfs(node.right);
        int robThisNode = node.value + left[1] + right[1];
        int skipThisNode = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        return new int[]{robThisNode, skipThisNode};
    }

    private static int height(TreeNode node, int[] best) {
        if (node == null) {
            return 0;
        }
        int leftHeight = height(node.left, best);
        int rightHeight = height(node.right, best);
        best[0] = Math.max(best[0], leftHeight + rightHeight);
        return 1 + Math.max(leftHeight, rightHeight);
    }
}
