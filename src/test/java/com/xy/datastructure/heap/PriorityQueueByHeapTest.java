package com.xy.datastructure.heap;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link PriorityQueueByHeap} 的单元测试。
 */
@DisplayName("PriorityQueueByHeap 优先队列")
class PriorityQueueByHeapTest {

    @Test
    @DisplayName("默认是最小值优先")
    void shouldDefaultToMinFirst() {
        PriorityQueueByHeap queue = new PriorityQueueByHeap();
        assertTrue(!queue.isMaxFirst());
        queue.offer(3);
        queue.offer(1);
        queue.offer(2);
        assertEquals(1, queue.poll());
        assertEquals(2, queue.poll());
        assertEquals(3, queue.poll());
        assertTrue(queue.isEmpty());
    }

    @Test
    @DisplayName("最大值优先模式")
    void shouldSupportMaxFirst() {
        PriorityQueueByHeap queue = new PriorityQueueByHeap(true);
        assertTrue(queue.isMaxFirst());
        queue.offer(3);
        queue.offer(1);
        queue.offer(2);
        assertArrayEquals(new int[]{3, 2, 1}, queue.drainAll());
    }

    @Test
    @DisplayName("peek / size / isEmpty")
    void shouldExposeBasicState() {
        PriorityQueueByHeap queue = new PriorityQueueByHeap();
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
        assertThrows(NoSuchElementException.class, queue::peek);

        queue.offer(5);
        queue.offer(9);
        assertEquals(2, queue.size());
        assertEquals(5, queue.peek());
        assertEquals(2, queue.size());
    }

    @Test
    @DisplayName("出队顺序与入队顺序无关，只由优先级决定")
    void shouldIgnoreInsertionOrder() {
        PriorityQueueByHeap queue = new PriorityQueueByHeap();
        int[] input = {9, 4, 7, 1, 8, 2, 6, 3, 5};
        for (int value : input) {
            queue.offer(value);
        }
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}, queue.drainAll());
    }

    @Test
    @DisplayName("清空后可继续使用")
    void shouldWorkAfterClear() {
        PriorityQueueByHeap queue = new PriorityQueueByHeap();
        queue.offer(1);
        queue.clear();
        assertTrue(queue.isEmpty());
        queue.offer(7);
        assertEquals(7, queue.poll());
    }
}
