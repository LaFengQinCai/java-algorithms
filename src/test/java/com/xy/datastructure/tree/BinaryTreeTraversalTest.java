package com.xy.datastructure.tree;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link BinaryTreeTraversal} 的单元测试。
 *
 * <p>统一用这棵树做基准：
 * <pre>
 *         4
 *       /   \
 *      2     6
 *     / \   / \
 *    1   3 5   7
 * </pre>
 */
@DisplayName("BinaryTreeTraversal 二叉树四种遍历")
class BinaryTreeTraversalTest {

    private static TreeNode sampleTree() {
        return new TreeNode(4,
                new TreeNode(2, new TreeNode(1), new TreeNode(3)),
                new TreeNode(6, new TreeNode(5), new TreeNode(7)));
    }

    @Test
    @DisplayName("空树的所有遍历返回空列表，高度为 0")
    void shouldHandleEmptyTree() {
        assertTrue(BinaryTreeTraversal.preorderRecursive(null).isEmpty());
        assertTrue(BinaryTreeTraversal.inorderIterative(null).isEmpty());
        assertTrue(BinaryTreeTraversal.postorderIterative(null).isEmpty());
        assertTrue(BinaryTreeTraversal.levelOrder(null).isEmpty());
        assertEquals(0, BinaryTreeTraversal.height(null));
        assertEquals(0, BinaryTreeTraversal.countNodes(null));
    }

    @Test
    @DisplayName("单节点树")
    void shouldHandleSingleNode() {
        TreeNode root = new TreeNode(42);
        assertEquals(List.of(42), BinaryTreeTraversal.preorderRecursive(root));
        assertEquals(List.of(42), BinaryTreeTraversal.inorderIterative(root));
        assertEquals(List.of(List.of(42)), BinaryTreeTraversal.levelOrderByLevel(root));
        assertEquals(1, BinaryTreeTraversal.height(root));
    }

    @Test
    @DisplayName("前序：根左右")
    void shouldDoPreorder() {
        assertEquals(List.of(4, 2, 1, 3, 6, 5, 7),
                BinaryTreeTraversal.preorderRecursive(sampleTree()));
    }

    @Test
    @DisplayName("中序：左根右")
    void shouldDoInorder() {
        assertEquals(List.of(1, 2, 3, 4, 5, 6, 7),
                BinaryTreeTraversal.inorderRecursive(sampleTree()));
    }

    @Test
    @DisplayName("后序：左右根")
    void shouldDoPostorder() {
        assertEquals(List.of(1, 3, 2, 5, 7, 6, 4),
                BinaryTreeTraversal.postorderRecursive(sampleTree()));
    }

    @Test
    @DisplayName("递归版与迭代版结果完全一致")
    void shouldAgreeBetweenRecursiveAndIterative() {
        TreeNode root = sampleTree();
        assertEquals(BinaryTreeTraversal.preorderRecursive(root),
                BinaryTreeTraversal.preorderIterative(root));
        assertEquals(BinaryTreeTraversal.inorderRecursive(root),
                BinaryTreeTraversal.inorderIterative(root));
        assertEquals(BinaryTreeTraversal.postorderRecursive(root),
                BinaryTreeTraversal.postorderIterative(root));
    }

    @Test
    @DisplayName("层序遍历按层平铺")
    void shouldDoLevelOrder() {
        assertEquals(List.of(4, 2, 6, 1, 3, 5, 7),
                BinaryTreeTraversal.levelOrder(sampleTree()));
        assertEquals(List.of(List.of(4), List.of(2, 6), List.of(1, 3, 5, 7)),
                BinaryTreeTraversal.levelOrderByLevel(sampleTree()));
    }

    @Test
    @DisplayName("退化链表：三种深度优先顺序不同，但节点数一致")
    void shouldHandleSkewedTree() {
        TreeNode root = new TreeNode(1);
        TreeNode current = root;
        for (int value = 2; value <= 5; value++) {
            current.right = new TreeNode(value);
            current = current.right;
        }
        assertEquals(List.of(1, 2, 3, 4, 5), BinaryTreeTraversal.preorderIterative(root));
        assertEquals(List.of(1, 2, 3, 4, 5), BinaryTreeTraversal.inorderIterative(root));
        assertEquals(List.of(5, 4, 3, 2, 1), BinaryTreeTraversal.postorderIterative(root));
        assertEquals(5, BinaryTreeTraversal.height(root));
    }

    @Test
    @DisplayName("树高与节点数")
    void shouldComputeHeightAndCount() {
        TreeNode root = sampleTree();
        assertEquals(3, BinaryTreeTraversal.height(root));
        assertEquals(7, BinaryTreeTraversal.countNodes(root));
    }
}
