package com.xy.datastructure.linear;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link DoublyLinkedList} 的单元测试。
 */
@DisplayName("DoublyLinkedList 手写双向链表")
class DoublyLinkedListTest {

    @Test
    @DisplayName("新建时为空，两端删除都抛 NoSuchElementException")
    void shouldStartEmpty() {
        DoublyLinkedList list = new DoublyLinkedList();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        assertArrayEquals(new int[0], list.toArray());
        assertThrows(NoSuchElementException.class, list::removeFirst);
        assertThrows(NoSuchElementException.class, list::removeLast);
    }

    @Test
    @DisplayName("两端插入：addLast 保序，addFirst 逆序")
    void shouldInsertAtBothEnds() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(2);
        list.addLast(3);
        list.addFirst(1);
        assertArrayEquals(new int[]{1, 2, 3}, list.toArray());
        assertEquals(3, list.size());
    }

    @Test
    @DisplayName("add(index) 插到头部、中间、末尾")
    void shouldInsertAtIndex() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(1);
        list.addLast(4);
        list.add(1, 2);
        list.add(2, 3);
        list.add(0, 0);
        list.add(5, 5);
        assertArrayEquals(new int[]{0, 1, 2, 3, 4, 5}, list.toArray());
    }

    @Test
    @DisplayName("get / set 按下标访问")
    void shouldGetAndSet() {
        DoublyLinkedList list = new DoublyLinkedList();
        for (int i = 1; i <= 5; i++) {
            list.addLast(i * 10);
        }
        assertEquals(10, list.get(0));
        assertEquals(50, list.get(4));
        assertEquals(30, list.set(2, 33));
        assertEquals(33, list.get(2));
    }

    @Test
    @DisplayName("两端删除都是 O(1) 语义：removeLast 不需要遍历")
    void shouldRemoveFromBothEnds() {
        DoublyLinkedList list = new DoublyLinkedList();
        for (int i = 1; i <= 4; i++) {
            list.addLast(i);
        }
        assertEquals(1, list.removeFirst());
        assertEquals(4, list.removeLast());
        assertArrayEquals(new int[]{2, 3}, list.toArray());
        assertEquals(2, list.removeFirst());
        assertEquals(3, list.removeLast());
        assertTrue(list.isEmpty());
    }

    @Test
    @DisplayName("removeAt 删除中间节点后前后链仍然正确")
    void shouldRemoveAtMiddle() {
        DoublyLinkedList list = new DoublyLinkedList();
        for (int i = 1; i <= 5; i++) {
            list.addLast(i);
        }
        assertEquals(3, list.removeAt(2));
        assertArrayEquals(new int[]{1, 2, 4, 5}, list.toArray());
        assertArrayEquals(new int[]{5, 4, 2, 1}, list.toReversedArray());
    }

    @Test
    @DisplayName("prev 链正确：反向导出与正向导出互为逆序")
    void shouldKeepPrevChainConsistent() {
        DoublyLinkedList list = new DoublyLinkedList();
        for (int i = 1; i <= 10; i++) {
            list.addLast(i);
        }
        int[] forward = list.toArray();
        int[] backward = list.toReversedArray();
        assertEquals(forward.length, backward.length);
        for (int i = 0; i < forward.length; i++) {
            assertEquals(forward[i], backward[backward.length - 1 - i]);
        }
    }

    @Test
    @DisplayName("大量两端交替操作后内容仍然正确")
    void shouldSurviveInterleavedOperations() {
        DoublyLinkedList list = new DoublyLinkedList();
        for (int i = 0; i < 500; i++) {
            list.addLast(i);
            if (i % 3 == 0) {
                list.addFirst(-i);
            }
        }
        assertEquals(500 + 167, list.size());
        assertEquals(-498, list.get(0));
        assertEquals(499, list.get(list.size() - 1));
    }

    @Test
    @DisplayName("下标越界抛 IndexOutOfBoundsException")
    void shouldThrowOnIllegalIndex() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.removeAt(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(2, 0));
    }

    @Test
    @DisplayName("indexOf / contains / clear")
    void shouldSearchAndClear() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(7);
        list.addLast(8);
        assertEquals(0, list.indexOf(7));
        assertEquals(-1, list.indexOf(99));
        assertTrue(list.contains(8));
        assertFalse(list.contains(99));

        list.clear();
        assertTrue(list.isEmpty());
        assertArrayEquals(new int[0], list.toReversedArray());
    }

    @Test
    @DisplayName("支持 for-each 遍历并保持顺序")
    void shouldSupportForEach() {
        DoublyLinkedList list = new DoublyLinkedList();
        for (int i = 1; i <= 4; i++) {
            list.addLast(i);
        }
        StringBuilder builder = new StringBuilder();
        for (int value : list) {
            builder.append(value);
        }
        assertEquals("1234", builder.toString());
    }

    @Test
    @DisplayName("toString 输出标准形式")
    void shouldPrintLikeList() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(1);
        list.addLast(2);
        assertEquals("[1, 2]", list.toString());
    }
}
