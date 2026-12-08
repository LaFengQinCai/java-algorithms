package com.xy.algorithm.dynamicprogramming;

import com.xy.datastructure.tree.TreeNode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * {@link TreeDp} 的单元测试。
 */
@DisplayName("TreeDp 树形动态规划")
class TreeDpTest {

    @Test
    @DisplayName("最大路径和：根 + 左右子树")
    void shouldComputeMaxPathSum() {
        TreeNode simple = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        assertEquals(6, TreeDp.maxPathSum(simple));

        TreeNode classic = new TreeNode(-10,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        assertEquals(42, TreeDp.maxPathSum(classic));
    }

    @Test
    @DisplayName("最大路径和：负数节点与单节点")
    void shouldHandleNegativeValues() {
        assertEquals(-3, TreeDp.maxPathSum(new TreeNode(-3)));
        TreeNode allNegative = new TreeNode(-2, new TreeNode(-1), null);
        assertEquals(-1, TreeDp.maxPathSum(allNegative), "负贡献的子树应被舍弃");
    }

    @Test
    @DisplayName("最大路径和：空树抛 IllegalArgumentException")
    void shouldRejectEmptyTree() {
        assertThrows(IllegalArgumentException.class, () -> TreeDp.maxPathSum(null));
    }

    @Test
    @DisplayName("打家劫舍 III：相邻节点不能同时选")
    void shouldRobOnTree() {
        TreeNode first = new TreeNode(3,
                new TreeNode(2, null, new TreeNode(3)),
                new TreeNode(3, null, new TreeNode(1)));
        assertEquals(7, TreeDp.robOnTree(first));

        TreeNode second = new TreeNode(3,
                new TreeNode(4, new TreeNode(1), new TreeNode(3)),
                new TreeNode(5, null, new TreeNode(1)));
        assertEquals(9, TreeDp.robOnTree(second));
    }

    @Test
    @DisplayName("打家劫舍 III：空树与单节点")
    void shouldRobEdgeCases() {
        assertEquals(0, TreeDp.robOnTree(null));
        assertEquals(5, TreeDp.robOnTree(new TreeNode(5)));
    }

    @Test
    @DisplayName("二叉树的直径（边数）")
    void shouldComputeDiameter() {
        TreeNode root = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3));
        assertEquals(3, TreeDp.diameterOfBinaryTree(root), "路径 4-2-1-3，共 3 条边");
        assertEquals(0, TreeDp.diameterOfBinaryTree(null));
        assertEquals(0, TreeDp.diameterOfBinaryTree(new TreeNode(1)));
        assertEquals(1, TreeDp.diameterOfBinaryTree(new TreeNode(1, new TreeNode(2), null)));
    }
}
