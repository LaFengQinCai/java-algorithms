package com.xy.datastructure.linear;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link LinkedQueue} 的单元测试。
 */
@DisplayName("LinkedQueue 手写链式队列")
class LinkedQueueTest {

    @Test
    @DisplayName("新建时为空，dequeue / peek 抛 NoSuchElementException")
    void shouldStartEmpty() {
        LinkedQueue queue = new LinkedQueue();
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
        assertThrows(NoSuchElementException.class, queue::dequeue);
        assertThrows(NoSuchElementException.class, queue::peek);
    }

    @Test
    @DisplayName("先进先出：dequeue 顺序与 enqueue 一致")
    void shouldBeFifo() {
        LinkedQueue queue = new LinkedQueue();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        assertEquals(1, queue.dequeue());
        assertEquals(2, queue.dequeue());
        assertEquals(3, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    @DisplayName("peek 不删除元素")
    void shouldPeekWithoutRemoving() {
        LinkedQueue queue = new LinkedQueue();
        queue.enqueue(5);
        assertEquals(5, queue.peek());
        assertEquals(1, queue.size());
    }

    @Test
    @DisplayName("进出交替，队列长度随之增减")
    void shouldHandleInterleavedOperations() {
        LinkedQueue queue = new LinkedQueue();
        for (int i = 1; i <= 5; i++) {
            queue.enqueue(i);
        }
        assertEquals(1, queue.dequeue());
        queue.enqueue(6);
        assertArrayEquals(new int[]{2, 3, 4, 5, 6}, queue.toArray());
        assertEquals(5, queue.size());
    }

    @Test
    @DisplayName("出队到空之后尾指针复位，可继续入队")
    void shouldResetTailWhenDrained() {
        LinkedQueue queue = new LinkedQueue();
        queue.enqueue(1);
        assertEquals(1, queue.dequeue());
        assertTrue(queue.isEmpty());

        queue.enqueue(2);
        queue.enqueue(3);
        assertArrayEquals(new int[]{2, 3}, queue.toArray());
        assertEquals(2, queue.dequeue());
        assertEquals(3, queue.dequeue());
    }

    @Test
    @DisplayName("大量元素进出无异常")
    void shouldHandleLargeVolume() {
        LinkedQueue queue = new LinkedQueue();
        for (int i = 0; i < 1000; i++) {
            queue.enqueue(i);
        }
        for (int i = 0; i < 1000; i++) {
            assertEquals(i, queue.dequeue());
        }
        assertTrue(queue.isEmpty());
    }

    @Test
    @DisplayName("toArray 顺序为队首到队尾")
    void shouldExportHeadToTail() {
        LinkedQueue queue = new LinkedQueue();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        assertArrayEquals(new int[]{1, 2, 3}, queue.toArray());
    }

    @Test
    @DisplayName("清空后可继续使用")
    void shouldWorkAfterClear() {
        LinkedQueue queue = new LinkedQueue();
        queue.enqueue(1);
        queue.clear();
        assertTrue(queue.isEmpty());
        queue.enqueue(2);
        assertEquals(2, queue.peek());
    }

    @Test
    @DisplayName("for-each 迭代顺序为队首到队尾")
    void shouldSupportForEach() {
        LinkedQueue queue = new LinkedQueue();
        queue.enqueue(1);
        queue.enqueue(2);
        StringBuilder builder = new StringBuilder();
        for (int value : queue) {
            builder.append(value);
        }
        assertEquals("12", builder.toString());
    }

    @Test
    @DisplayName("toString 标注队首方向")
    void shouldPrintWithHeadMarker() {
        LinkedQueue queue = new LinkedQueue();
        queue.enqueue(1);
        queue.enqueue(2);
        assertEquals("[1, 2] <- 队首在左侧", queue.toString());
    }
}
