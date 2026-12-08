package com.xy.datastructure.tree;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link BinarySearchTree} 的单元测试。
 */
@DisplayName("BinarySearchTree 二叉搜索树")
class BinarySearchTreeTest {

    @Test
    @DisplayName("新建时为空，min / max 抛 NoSuchElementException")
    void shouldStartEmpty() {
        BinarySearchTree tree = new BinarySearchTree();
        assertTrue(tree.isEmpty());
        assertEquals(0, tree.size());
        assertThrows(NoSuchElementException.class, tree::min);
        assertThrows(NoSuchElementException.class, tree::max);
    }

    @Test
    @DisplayName("插入后中序遍历为升序")
    void shouldKeepInorderSorted() {
        BinarySearchTree tree = new BinarySearchTree();
        for (int value : new int[]{5, 3, 8, 1, 4, 7, 9}) {
            assertTrue(tree.insert(value));
        }
        assertEquals(List.of(1, 3, 4, 5, 7, 8, 9), tree.inorder());
        assertEquals(7, tree.size());
        assertTrue(tree.isValid());
    }

    @Test
    @DisplayName("重复值不插入")
    void shouldIgnoreDuplicates() {
        BinarySearchTree tree = new BinarySearchTree();
        assertTrue(tree.insert(5));
        assertFalse(tree.insert(5));
        assertEquals(1, tree.size());
    }

    @Test
    @DisplayName("contains 按大小关系剪枝")
    void shouldContainInsertedValues() {
        BinarySearchTree tree = new BinarySearchTree();
        for (int value : new int[]{5, 3, 8}) {
            tree.insert(value);
        }
        assertTrue(tree.contains(3));
        assertTrue(tree.contains(8));
        assertFalse(tree.contains(4));
    }

    @Test
    @DisplayName("min / max")
    void shouldExposeMinAndMax() {
        BinarySearchTree tree = new BinarySearchTree();
        for (int value : new int[]{5, 3, 8, 1, 9}) {
            tree.insert(value);
        }
        assertEquals(1, tree.min());
        assertEquals(9, tree.max());
    }

    @Test
    @DisplayName("删除叶子节点")
    void shouldRemoveLeaf() {
        BinarySearchTree tree = new BinarySearchTree();
        for (int value : new int[]{5, 3, 8}) {
            tree.insert(value);
        }
        assertTrue(tree.remove(3));
        assertEquals(List.of(5, 8), tree.inorder());
        assertTrue(tree.isValid());
        assertEquals(2, tree.size());
    }

    @Test
    @DisplayName("删除只有一个孩子的节点")
    void shouldRemoveNodeWithSingleChild() {
        BinarySearchTree tree = new BinarySearchTree();
        for (int value : new int[]{5, 3, 1}) {
            tree.insert(value);
        }
        assertTrue(tree.remove(3));
        assertEquals(List.of(1, 5), tree.inorder());
        assertTrue(tree.isValid());
    }

    @Test
    @DisplayName("删除有两个孩子的节点：用中序后继替换")
    void shouldRemoveNodeWithTwoChildren() {
        BinarySearchTree tree = new BinarySearchTree();
        for (int value : new int[]{5, 3, 8, 1, 4, 7, 9}) {
            tree.insert(value);
        }
        assertTrue(tree.remove(3));
        assertEquals(List.of(1, 4, 5, 7, 8, 9), tree.inorder());
        assertTrue(tree.isValid());
        assertEquals(6, tree.size());

        assertTrue(tree.remove(5));
        assertEquals(List.of(1, 4, 7, 8, 9), tree.inorder());
        assertTrue(tree.isValid());
        assertFalse(tree.remove(999));
    }

    @Test
    @DisplayName("升序插入会退化成链表，高度等于节点数")
    void shouldDegenerateOnSortedInput() {
        BinarySearchTree tree = new BinarySearchTree();
        for (int value = 1; value <= 10; value++) {
            tree.insert(value);
        }
        assertEquals(10, tree.height(), "退化后树高等于节点数，操作退化为 O(n)");
        assertTrue(tree.isValid());
    }

    @Test
    @DisplayName("清空所有节点后回到空树状态")
    void shouldBeEmptyAfterRemovingAll() {
        BinarySearchTree tree = new BinarySearchTree();
        int[] values = {5, 3, 8, 1, 4, 7, 9};
        for (int value : values) {
            tree.insert(value);
        }
        for (int value : values) {
            assertTrue(tree.remove(value));
        }
        assertTrue(tree.isEmpty());
        assertEquals(0, tree.size());
        assertEquals(0, tree.height());
        assertTrue(tree.isValid());
    }
}
