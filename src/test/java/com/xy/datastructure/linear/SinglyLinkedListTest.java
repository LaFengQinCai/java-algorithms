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
 * {@link SinglyLinkedList} 的单元测试。
 */
@DisplayName("SinglyLinkedList 手写单链表")
class SinglyLinkedListTest {

    @Test
    @DisplayName("新建时为空，删除会抛 NoSuchElementException")
    void shouldStartEmpty() {
        SinglyLinkedList list = new SinglyLinkedList();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        assertArrayEquals(new int[0], list.toArray());
        assertThrows(NoSuchElementException.class, list::removeFirst);
        assertThrows(NoSuchElementException.class, list::removeLast);
    }

    @Test
    @DisplayName("addFirst 逐个插到头部，顺序与插入顺序相反")
    void shouldAddFirstReversed() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addFirst(1);
        list.addFirst(2);
        list.addFirst(3);
        assertArrayEquals(new int[]{3, 2, 1}, list.toArray());
        assertEquals(3, list.size());
    }

    @Test
    @DisplayName("addLast 保持顺序，且尾指针让追加为 O(1)")
    void shouldAddLastInOrder() {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int i = 1; i <= 5; i++) {
            list.addLast(i);
        }
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, list.toArray());
    }

    @Test
    @DisplayName("add(index) 插到中间与末尾")
    void shouldInsertAtIndex() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(1);
        list.addLast(3);
        list.add(1, 2);
        assertArrayEquals(new int[]{1, 2, 3}, list.toArray());
        list.add(3, 4);
        assertArrayEquals(new int[]{1, 2, 3, 4}, list.toArray());
        list.add(0, 0);
        assertArrayEquals(new int[]{0, 1, 2, 3, 4}, list.toArray());
    }

    @Test
    @DisplayName("get / set 按下标访问")
    void shouldGetAndSet() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        assertEquals(20, list.get(1));
        assertEquals(10, list.set(0, 11));
        assertArrayEquals(new int[]{11, 20}, list.toArray());
    }

    @Test
    @DisplayName("removeFirst / removeLast / removeAt")
    void shouldRemoveFromBothEndsAndMiddle() {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int i = 1; i <= 4; i++) {
            list.addLast(i);
        }
        assertEquals(1, list.removeFirst());
        assertEquals(4, list.removeLast());
        assertArrayEquals(new int[]{2, 3}, list.toArray());
        assertEquals(3, list.removeAt(1));
        assertArrayEquals(new int[]{2}, list.toArray());

        assertEquals(2, list.removeLast());
        assertTrue(list.isEmpty());
    }

    @Test
    @DisplayName("下标越界抛 IndexOutOfBoundsException")
    void shouldThrowOnIllegalIndex() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.removeAt(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(2, 0));
    }

    @Test
    @DisplayName("reverse 原地反转，反转后尾指针仍然有效")
    void shouldReverseInPlaceAndKeepTailValid() {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int i = 1; i <= 4; i++) {
            list.addLast(i);
        }
        list.reverse();
        assertArrayEquals(new int[]{4, 3, 2, 1}, list.toArray());
        assertEquals(4, list.size());

        list.addLast(9);
        assertArrayEquals(new int[]{4, 3, 2, 1, 9}, list.toArray());
        assertEquals(4, list.indexOf(9));
        assertEquals(9, list.removeLast());
    }

    @Test
    @DisplayName("空链表与单节点链表反转都正确")
    void shouldReverseEdgeCases() {
        SinglyLinkedList empty = new SinglyLinkedList();
        empty.reverse();
        assertTrue(empty.isEmpty());
        empty.addFirst(1);
        assertArrayEquals(new int[]{1}, empty.toArray());

        SinglyLinkedList single = new SinglyLinkedList();
        single.addLast(7);
        single.reverse();
        assertArrayEquals(new int[]{7}, single.toArray());
        single.addLast(8);
        assertArrayEquals(new int[]{7, 8}, single.toArray());
    }

    @Test
    @DisplayName("支持 for-each 遍历")
    void shouldSupportForEach() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        int sum = 0;
        for (int value : list) {
            sum += value;
        }
        assertEquals(6, sum);
    }

    @Test
    @DisplayName("indexOf / contains / clear")
    void shouldSearchAndClear() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(5);
        list.addLast(6);
        assertEquals(0, list.indexOf(5));
        assertEquals(-1, list.indexOf(99));
        assertTrue(list.contains(6));
        assertFalse(list.contains(99));

        list.clear();
        assertTrue(list.isEmpty());
        assertArrayEquals(new int[0], list.toArray());
        list.addLast(1);
        assertArrayEquals(new int[]{1}, list.toArray());
    }

    @Test
    @DisplayName("toString 输出标准形式")
    void shouldPrintLikeList() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(1);
        list.addLast(2);
        assertEquals("[1, 2]", list.toString());
    }
}
