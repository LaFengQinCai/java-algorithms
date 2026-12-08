package com.xy.datastructure.tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/**
 * 二叉树的四种遍历：前序、中序、后序、层序。
 *
 * <p>三种深度优先遍历各有递归与迭代两版。递归写法与「访问顺序」一一对应，好读但受调用栈深度限制；
 * 迭代写法用显式栈，面试里更常被要求手写。
 *
 * <p>三条经验：
 * <ul>
 *   <li><b>前序</b>迭代最简单：入栈时就访问，左右孩子按「先右后左」压栈。</li>
 *   <li><b>中序</b>迭代的核心是「一路向左压栈，弹出时访问，再转向右子树」。</li>
 *   <li><b>后序</b>迭代可以取巧：按「根→右→左」访问后再整体反转，得到「左→右→根」。</li>
 * </ul>
 *
 * <p>时间复杂度 O(n)，空间 O(h)（h 为树高，层序遍历是 O(最大层宽)）。
 */
public final class BinaryTreeTraversal {

    private BinaryTreeTraversal() {
    }

    /**
     * 前序遍历（递归）：根 → 左 → 右。
     *
     * @param root 根节点，可为 {@code null}
     * @return 访问序列
     */
    public static List<Integer> preorderRecursive(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        preorder(root, result);
        return result;
    }

    /**
     * 前序遍历（迭代）。
     *
     * @param root 根节点，可为 {@code null}
     * @return 访问序列
     */
    public static List<Integer> preorderIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            result.add(node.value);
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }
        }
        return result;
    }

    /**
     * 中序遍历（递归）：左 → 根 → 右。对二叉搜索树来说就是升序序列。
     *
     * @param root 根节点，可为 {@code null}
     * @return 访问序列
     */
    public static List<Integer> inorderRecursive(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    /**
     * 中序遍历（迭代）。
     *
     * @param root 根节点，可为 {@code null}
     * @return 访问序列
     */
    public static List<Integer> inorderIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            TreeNode node = stack.pop();
            result.add(node.value);
            current = node.right;
        }
        return result;
    }

    /**
     * 后序遍历（递归）：左 → 右 → 根。
     *
     * @param root 根节点，可为 {@code null}
     * @return 访问序列
     */
    public static List<Integer> postorderRecursive(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        postorder(root, result);
        return result;
    }

    /**
     * 后序遍历（迭代）：按「根 → 右 → 左」收集后整体反转。
     *
     * @param root 根节点，可为 {@code null}
     * @return 访问序列
     */
    public static List<Integer> postorderIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            result.add(node.value);
            if (node.left != null) {
                stack.push(node.left);
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }
        Collections.reverse(result);
        return result;
    }

    /**
     * 层序遍历（BFS），每层从左到右平铺。
     *
     * @param root 根节点，可为 {@code null}
     * @return 访问序列
     */
    public static List<Integer> levelOrder(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            result.add(node.value);
            if (node.left != null) {
                queue.offer(node.left);
            }
            if (node.right != null) {
                queue.offer(node.right);
            }
        }
        return result;
    }

    /**
     * 分层输出（BFS），每一项是一层的取值。
     *
     * @param root 根节点，可为 {@code null}
     * @return 每层的值列表
     */
    public static List<List<Integer>> levelOrderByLevel(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> level = new ArrayList<>(levelSize);
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                level.add(node.value);
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
            result.add(level);
        }
        return result;
    }

    /**
     * 树高（节点数），空树为 0，单节点为 1。
     *
     * @param root 根节点
     * @return 树高
     */
    public static int height(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(height(root.left), height(root.right));
    }

    /**
     * 节点总数。
     *
     * @param root 根节点
     * @return 节点数
     */
    public static int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    private static void preorder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        result.add(node.value);
        preorder(node.left, result);
        preorder(node.right, result);
    }

    private static void inorder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        inorder(node.left, result);
        result.add(node.value);
        inorder(node.right, result);
    }

    private static void postorder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        postorder(node.left, result);
        postorder(node.right, result);
        result.add(node.value);
    }
}
