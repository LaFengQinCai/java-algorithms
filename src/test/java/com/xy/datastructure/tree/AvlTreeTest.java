package com.xy.datastructure.tree;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;
import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link AvlTree} 的单元测试。
 */
@DisplayName("AvlTree 自平衡二叉搜索树")
class AvlTreeTest {

    @Test
    @DisplayName("新建时为空，高度为 0")
    void shouldStartEmpty() {
        AvlTree tree = new AvlTree();
        assertTrue(tree.isEmpty());
        assertEquals(0, tree.size());
        assertEquals(0, tree.height());
        assertTrue(tree.isBalanced());
        assertFalse(tree.contains(1));
        assertFalse(tree.remove(1));
    }

    @Test
    @DisplayName("升序插入 15 个元素后仍是平衡树，高度为 4")
    void shouldStayBalancedOnSortedInput() {
        AvlTree tree = new AvlTree();
        for (int value = 1; value <= 15; value++) {
            tree.insert(value);
        }
        assertEquals(15, tree.size());
        assertEquals(4, tree.height(), "15 个节点满二叉树高度正好是 4");
        assertTrue(tree.isBalanced());
        assertEquals(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15), tree.inorder());
    }

    @Test
    @DisplayName("四种失衡情形都能通过旋转修正")
    void shouldFixAllRotationCases() {
        // LL：右旋
        AvlTree ll = new AvlTree();
        for (int value : new int[]{30, 20, 10}) {
            ll.insert(value);
        }
        assertEquals(2, ll.height());
        assertTrue(ll.isBalanced());

        // RR：左旋
        AvlTree rr = new AvlTree();
        for (int value : new int[]{10, 20, 30}) {
            rr.insert(value);
        }
        assertEquals(2, rr.height());
        assertTrue(rr.isBalanced());

        // LR：先左旋再右旋
        AvlTree lr = new AvlTree();
        for (int value : new int[]{30, 10, 20}) {
            lr.insert(value);
        }
        assertEquals(2, lr.height());
        assertTrue(lr.isBalanced());

        // RL：先右旋再左旋
        AvlTree rl = new AvlTree();
        for (int value : new int[]{10, 30, 20}) {
            rl.insert(value);
        }
        assertEquals(2, rl.height());
        assertTrue(rl.isBalanced());
    }

    @Test
    @DisplayName("重复插入不改变元素数量")
    void shouldIgnoreDuplicates() {
        AvlTree tree = new AvlTree();
        tree.insert(5);
        tree.insert(5);
        assertEquals(1, tree.size());
    }

    @Test
    @DisplayName("contains 能查到所有已插入值")
    void shouldContainInsertedValues() {
        AvlTree tree = new AvlTree();
        for (int value = 0; value < 50; value += 2) {
            tree.insert(value);
        }
        assertTrue(tree.contains(0));
        assertTrue(tree.contains(48));
        assertFalse(tree.contains(1));
        assertFalse(tree.contains(100));
    }

    @Test
    @DisplayName("删除叶子 / 单孩子 / 双孩子节点后仍然平衡")
    void shouldStayBalancedAfterRemoval() {
        AvlTree tree = new AvlTree();
        for (int value = 1; value <= 15; value++) {
            tree.insert(value);
        }
        assertTrue(tree.remove(1));
        assertTrue(tree.remove(2));
        assertTrue(tree.remove(8));
        assertEquals(12, tree.size());
        assertTrue(tree.isBalanced());
        assertEquals(List.of(3, 4, 5, 6, 7, 9, 10, 11, 12, 13, 14, 15), tree.inorder());
        assertFalse(tree.contains(8));
    }

    @Test
    @DisplayName("随机插入删除后与 TreeSet 对拍，始终平衡")
    void shouldMatchTreeSetUnderRandomOperations() {
        Random random = new Random(7);
        AvlTree tree = new AvlTree();
        TreeSet<Integer> model = new TreeSet<>();

        for (int i = 0; i < 300; i++) {
            int value = random.nextInt(500);
            tree.insert(value);
            model.add(value);
        }
        assertEquals(model.size(), tree.size());
        assertEquals(List.copyOf(model), tree.inorder());
        assertTrue(tree.isBalanced());

        for (int i = 0; i < 200; i++) {
            int value = random.nextInt(500);
            assertEquals(model.remove(value), tree.remove(value));
        }
        assertEquals(model.size(), tree.size());
        assertEquals(List.copyOf(model), tree.inorder());
        assertTrue(tree.isBalanced());
    }

    @Test
    @DisplayName("降序插入也不会退化")
    void shouldStayBalancedOnDescendingInput() {
        AvlTree tree = new AvlTree();
        for (int value = 100; value > 0; value--) {
            tree.insert(value);
        }
        assertEquals(100, tree.size());
        assertTrue(tree.height() <= 8, "100 个节点的平衡树高度不会超过 8，实际: " + tree.height());
        assertTrue(tree.isBalanced());
    }
}
