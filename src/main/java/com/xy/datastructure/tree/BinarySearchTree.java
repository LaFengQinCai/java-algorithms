package com.xy.datastructure.tree;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * 手写二叉搜索树（BST）。
 *
 * <p>不变量：任意节点都满足「左子树所有值 &lt; 该节点值 &lt; 右子树所有值」，
 * 因此中序遍历天然升序，查找可以按大小关系剪枝，平均 O(log n)。
 *
 * <p>删除分三种情况，这是 BST 最容易写错的地方：
 * <ul>
 *   <li>叶子节点：直接删除。</li>
 *   <li>只有一个孩子：用孩子顶替自己。</li>
 *   <li>两个孩子：用右子树的最小值（中序后继）替换自己的值，再去右子树删掉那个后继。</li>
 * </ul>
 *
 * <p><b>退化问题</b>：如果按升序插入 1,2,3,...,n，树会退化成一条链，所有操作变成 O(n)。
 * 这正是 {@link AvlTree} 要解决的问题。
 *
 * <p>操作复杂度：平均 O(log n)，最坏 O(n)。重复值不插入（本实现的选择）。
 */
public class BinarySearchTree {

    private TreeNode root;

    private int size;

    /**
     * 根节点。
     *
     * @return 根节点；空树返回 {@code null}
     */
    public TreeNode root() {
        return root;
    }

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
     * 插入。重复值会被忽略。
     *
     * @param value 待插入的值
     * @return 插入成功返回 {@code true}，值已存在返回 {@code false}
     */
    public boolean insert(int value) {
        if (root == null) {
            root = new TreeNode(value);
            size++;
            return true;
        }
        TreeNode current = root;
        while (true) {
            if (value == current.value) {
                return false;
            }
            if (value < current.value) {
                if (current.left == null) {
                    current.left = new TreeNode(value);
                    size++;
                    return true;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new TreeNode(value);
                    size++;
                    return true;
                }
                current = current.right;
            }
        }
    }

    /**
     * 是否包含某个值。
     *
     * @param value 待查找的值
     * @return 存在返回 {@code true}
     */
    public boolean contains(int value) {
        TreeNode current = root;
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
     * 最小值。
     *
     * @return 最小的值
     * @throws NoSuchElementException 空树时抛出
     */
    public int min() {
        requireNonEmpty();
        return minNode(root).value;
    }

    /**
     * 最大值。
     *
     * @return 最大的值
     * @throws NoSuchElementException 空树时抛出
     */
    public int max() {
        requireNonEmpty();
        TreeNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.value;
    }

    /**
     * 中序遍历，结果升序。
     *
     * @return 有序序列
     */
    public List<Integer> inorder() {
        List<Integer> result = new ArrayList<>(size);
        collectInorder(root, result);
        return result;
    }

    /**
     * 树高（节点数）。
     *
     * @return 树高，空树为 0
     */
    public int height() {
        return BinaryTreeTraversal.height(root);
    }

    /**
     * 校验 BST 不变量是否成立（用于测试与自检）。
     *
     * @return 是合法 BST 返回 {@code true}
     */
    public boolean isValid() {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private TreeNode remove(TreeNode node, int value) {
        if (node == null) {
            return null;
        }
        if (value < node.value) {
            node.left = remove(node.left, value);
        } else if (value > node.value) {
            node.right = remove(node.right, value);
        } else {
            // 注意：size 只在真正摘掉节点的分支里递减。两个孩子的情况由 removeMin 负责递减，
            // 这里若先减一次就会重复计数。
            if (node.left == null) {
                size--;
                return node.right;
            }
            if (node.right == null) {
                size--;
                return node.left;
            }
            TreeNode successor = minNode(node.right);
            node.value = successor.value;
            node.right = removeMin(node.right);
        }
        return node;
    }

    private TreeNode removeMin(TreeNode node) {
        if (node.left == null) {
            size--;
            return node.right;
        }
        node.left = removeMin(node.left);
        return node;
    }

    private TreeNode minNode(TreeNode node) {
        TreeNode current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    private void requireNonEmpty() {
        if (isEmpty()) {
            throw new NoSuchElementException("树为空");
        }
    }

    private void collectInorder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        collectInorder(node.left, result);
        result.add(node.value);
        collectInorder(node.right, result);
    }

    private boolean isValid(TreeNode node, long lower, long upper) {
        if (node == null) {
            return true;
        }
        if (node.value <= lower || node.value >= upper) {
            return false;
        }
        return isValid(node.left, lower, node.value) && isValid(node.right, node.value, upper);
    }
}
