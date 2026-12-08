package com.xy.datastructure.linear;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link ArrayDequeImpl} 的单元测试，重点覆盖环形下标的回绕与扩容。
 */
@DisplayName("ArrayDequeImpl 手写环形数组双端队列")
class ArrayDequeImplTest {

    @Test
    @DisplayName("新建时为空，两端删除都抛 NoSuchElementException")
    void shouldStartEmpty() {
        ArrayDequeImpl deque = new ArrayDequeImpl();
        assertTrue(deque.isEmpty());
        assertEquals(0, deque.size());
        assertThrows(NoSuchElementException.class, deque::removeFirst);
        assertThrows(NoSuchElementException.class, deque::removeLast);
        assertThrows(NoSuchElementException.class, deque::peekFirst);
        assertThrows(NoSuchElementException.class, deque::peekLast);
    }

    @Test
    @DisplayName("初始容量为负抛 IllegalArgumentException")
    void shouldRejectNegativeCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new ArrayDequeImpl(-1));
    }

    @Test
    @DisplayName("当队列用：addLast + removeFirst 是先进先出")
    void shouldBehaveAsQueue() {
        ArrayDequeImpl deque = new ArrayDequeImpl();
        deque.addLast(1);
        deque.addLast(2);
        deque.addLast(3);
        assertEquals(1, deque.removeFirst());
        assertEquals(2, deque.removeFirst());
        assertEquals(3, deque.removeFirst());
        assertTrue(deque.isEmpty());
    }

    @Test
    @DisplayName("当栈用：addLast + removeLast 是后进先出")
    void shouldBehaveAsStack() {
        ArrayDequeImpl deque = new ArrayDequeImpl();
        deque.addLast(1);
        deque.addLast(2);
        deque.addLast(3);
        assertEquals(3, deque.removeLast());
        assertEquals(2, deque.removeLast());
        assertEquals(1, deque.removeLast());
        assertTrue(deque.isEmpty());
    }

    @Test
    @DisplayName("addFirst 从头部插入，顺序逆序")
    void shouldAddFirstReversed() {
        ArrayDequeImpl deque = new ArrayDequeImpl(4);
        deque.addFirst(1);
        deque.addFirst(2);
        deque.addFirst(3);
        deque.addFirst(4);
        assertArrayEquals(new int[]{4, 3, 2, 1}, deque.toArray());
        assertEquals(4, deque.peekFirst());
        assertEquals(1, deque.peekLast());
    }

    @Test
    @DisplayName("环形回绕：数组装满并绕回后逻辑顺序仍正确")
    void shouldWrapAroundCorrectly() {
        ArrayDequeImpl deque = new ArrayDequeImpl(4);
        deque.addLast(1);
        deque.addLast(2);
        deque.addLast(3);
        assertEquals(1, deque.removeFirst());
        assertEquals(2, deque.removeFirst());
        deque.addLast(4);
        deque.addLast(5);
        deque.addLast(6);
        assertArrayEquals(new int[]{3, 4, 5, 6}, deque.toArray());
    }

    @Test
    @DisplayName("队首不在数组起点时扩容，顺序仍然正确")
    void shouldGrowWhenHeadIsNotZero() {
        ArrayDequeImpl deque = new ArrayDequeImpl(4);
        deque.addLast(1);
        deque.addLast(2);
        deque.addLast(3);
        deque.removeFirst();
        deque.removeFirst();
        deque.addLast(4);
        deque.addLast(5);
        deque.addLast(6);
        assertArrayEquals(new int[]{3, 4, 5, 6}, deque.toArray());

        deque.addLast(7);
        deque.addLast(8);
        assertArrayEquals(new int[]{3, 4, 5, 6, 7, 8}, deque.toArray());
        assertEquals(6, deque.size());
    }

    @Test
    @DisplayName("get(0) 是队首，get(size-1) 是队尾")
    void shouldGetByLogicalIndex() {
        ArrayDequeImpl deque = new ArrayDequeImpl(4);
        deque.addLast(10);
        deque.addLast(20);
        deque.addLast(30);
        deque.removeFirst();
        deque.addLast(40);
        assertEquals(20, deque.get(0));
        assertEquals(40, deque.get(2));
        assertThrows(IndexOutOfBoundsException.class, () -> deque.get(3));
        assertThrows(IndexOutOfBoundsException.class, () -> deque.get(-1));
    }

    @Test
    @DisplayName("清空后可继续使用")
    void shouldWorkAfterClear() {
        ArrayDequeImpl deque = new ArrayDequeImpl(4);
        deque.addLast(1);
        deque.addFirst(0);
        deque.clear();
        assertTrue(deque.isEmpty());
        deque.addLast(9);
        assertArrayEquals(new int[]{9}, deque.toArray());
    }

    @Test
    @DisplayName("for-each 迭代顺序为队首到队尾")
    void shouldSupportForEach() {
        ArrayDequeImpl deque = new ArrayDequeImpl(4);
        deque.addLast(1);
        deque.addLast(2);
        deque.addFirst(0);
        StringBuilder builder = new StringBuilder();
        for (int value : deque) {
            builder.append(value);
        }
        assertEquals("012", builder.toString());
    }

    @Test
    @DisplayName("toString 输出逻辑顺序")
    void shouldPrintLogicalOrder() {
        ArrayDequeImpl deque = new ArrayDequeImpl(4);
        deque.addLast(1);
        deque.addFirst(0);
        assertEquals("[0, 1]", deque.toString());
    }
}
