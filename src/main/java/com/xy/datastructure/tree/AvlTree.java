package com.xy.datastructure.tree;

import java.util.ArrayList;
import java.util.List;

/**
 * 手写 AVL 树（自平衡二叉搜索树）。
 *
 * <p>解决的问题：普通 BST 在按升序插入时退化成链表，操作从 O(log n) 恶化到 O(n)。
 * AVL 树通过保证「任意节点的左右子树高度差不超过 1」把树高压在 O(log n)。
 *
 * <p>不变量靠两种手段维持：
 * <ul>
 *   <li>每个节点缓存自己的高度，插入/删除后回溯更新。</li>
 *   <li>失衡时旋转。四种情形对应两种基本旋转的组合：
 *       LL → 右旋；RR → 左旋；LR → 先对左孩子左旋再右旋；RL → 先对右孩子右旋再左旋。</li>
 * </ul>
 *
 * <p>旋转的本质是「把较重的孩子提上来，自己下沉一层」，同时保持中序顺序不变。
 *
 * <p>操作复杂度：查找、插入、删除都是 O(log n)。
 */
public class AvlTree {

    private static final class AvlNode {

        int value;

        AvlNode left;

        AvlNode right;

        /** 以本节点为根的子树高度（叶子为 1）。 */
        int height = 1;

        AvlNode(int value) {
            this.value = value;
        }
    }

    private AvlNode root;

    private int size;

    /**
     * 节点数。
     *
     * @return 元素个数
     */
    public int size() {
        return size;
    }

    /**
     * 是否为空。
     *
     * @return 空树返回 {@code true}
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * 树高（节点数），空树为 0。
     *
     * @return 树高
     */
    public int height() {
        return height(root);
    }

    /**
     * 插入。重复值忽略。
     *
     * @param value 待插入的值
     */
    public void insert(int value) {
        root = insert(root, value);
    }

    /**
     * 是否包含某个值。
     *
     * @param value 待查找的值
     * @return 存在返回 {@code true}
     */
    public boolean contains(int value) {
        AvlNode current = root;
        while (current != null) {
            if (value == current.value) {
                return true;
            }
            current = value < current.value ? current.left : current.right;
        }
        return false;
    }

    /**
     * 删除。
     *
     * @param value 待删除的值
     * @return 删除成功返回 {@code true}，值不存在返回 {@code false}
     */
    public boolean remove(int value) {
        if (!contains(value)) {
            return false;
        }
        root = remove(root, value);
        return true;
    }

    /**
     * 中序遍历，结果升序。
     *
     * @return 有序序列
     */
    public List<Integer> inorder() {
        List<Integer> result = new ArrayList<>(size);
        collect(root, result);
        return result;
    }

    /**
     * 校验平衡不变量（任意节点左右子树高度差不超过 1），用于测试与自检。
     *
     * @return 平衡返回 {@code true}
     */
    public boolean isBalanced() {
        return isBalanced(root);
    }

    private AvlNode insert(AvlNode node, int value) {
        if (node == null) {
            size++;
            return new AvlNode(value);
        }
        if (value < node.value) {
            node.left = insert(node.left, value);
        } else if (value > node.value) {
            node.right = insert(node.right, value);
        } else {
            return node;
        }
        updateHeight(node);
        return rebalance(node);
    }

    private AvlNode remove(AvlNode node, int value) {
        if (node == null) {
            return null;
        }
        if (value < node.value) {
            node.left = remove(node.left, value);
        } else if (value > node.value) {
            node.right = remove(node.right, value);
        } else {
            if (node.left == null) {
                size--;
                return node.right;
            }
            if (node.right == null) {
                size--;
                return node.left;
            }
            AvlNode successor = node.right;
            while (successor.left != null) {
                successor = successor.left;
            }
            node.value = successor.value;
            node.right = removeMin(node.right);
        }
        updateHeight(node);
        return rebalance(node);
    }

    private AvlNode removeMin(AvlNode node) {
        if (node.left == null) {
            size--;
            return node.right;
        }
        node.left = removeMin(node.left);
        updateHeight(node);
        return rebalance(node);
    }

    /** 根据平衡因子决定是否需要旋转，以及旋转几次。 */
    private AvlNode rebalance(AvlNode node) {
        int factor = balanceFactor(node);
        if (factor > 1) {
            if (balanceFactor(node.left) < 0) {
                node.left = rotateLeft(node.left);
            }
            return rotateRight(node);
        }
        if (factor < -1) {
            if (balanceFactor(node.right) > 0) {
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node);
        }
        return node;
    }

    /** 右旋：左孩子上升为根。 */
    private AvlNode rotateRight(AvlNode node) {
        AvlNode pivot = node.left;
        node.left = pivot.right;
        pivot.right = node;
        updateHeight(node);
        updateHeight(pivot);
        return pivot;
    }

    /** 左旋：右孩子上升为根。 */
    private AvlNode rotateLeft(AvlNode node) {
        AvlNode pivot = node.right;
        node.right = pivot.left;
        pivot.left = node;
        updateHeight(node);
        updateHeight(pivot);
        return pivot;
    }

    private void updateHeight(AvlNode node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    private int balanceFactor(AvlNode node) {
        return height(node.left) - height(node.right);
    }

    private int height(AvlNode node) {
        return node == null ? 0 : node.height;
    }

    private void collect(AvlNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        collect(node.left, result);
        result.add(node.value);
        collect(node.right, result);
    }

    private boolean isBalanced(AvlNode node) {
        if (node == null) {
            return true;
        }
        if (Math.abs(balanceFactor(node)) > 1) {
            return false;
        }
        return isBalanced(node.left) && isBalanced(node.right);
    }
}
