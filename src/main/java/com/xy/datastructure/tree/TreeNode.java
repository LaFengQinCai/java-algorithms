package com.xy.datastructure.tree;

/**
 * 二叉树节点。
 *
 * <p>本包内的树结构统一用这个节点，避免每个类各写一份。字段直接暴露，因为树结构本身
 * 不是封装的重点，重点是遍历与平衡算法。
 *
 * <p>注意：这是「数据结构实现」用的节点，与刷题用的
 * {@code com.xy.leetcode.common.datastructure.TreeNode} 是两个类，只是形状相同。
 */
public class TreeNode {

    /** 节点值。 */
    public int value;

    /** 左子树，可为 {@code null}。 */
    public TreeNode left;

    /** 右子树，可为 {@code null}。 */
    public TreeNode right;

    /**
     * 创建叶子节点。
     *
     * @param value 节点值
     */
    public TreeNode(int value) {
        this.value = value;
    }

    /**
     * 创建带子树的节点。
     *
     * @param value 节点值
     * @param left  左子树
     * @param right 右子树
     */
    public TreeNode(int value, TreeNode left, TreeNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
