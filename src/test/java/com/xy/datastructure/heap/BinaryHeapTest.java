package com.xy.datastructure.heap;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link BinaryHeap} 的单元测试。
 */
@DisplayName("BinaryHeap 手写二叉堆")
class BinaryHeapTest {

    @Test
    @DisplayName("新建时为空，pop / peek 抛 NoSuchElementException")
    void shouldStartEmpty() {
        BinaryHeap heap = new BinaryHeap();
        assertTrue(heap.isEmpty());
        assertEquals(0, heap.size());
        assertThrows(NoSuchElementException.class, heap::pop);
        assertThrows(NoSuchElementException.class, heap::peek);
        assertTrue(!heap.isMaxHeap());
    }

    @Test
    @DisplayName("小顶堆出堆顺序为升序")
    void shouldPopAscendingForMinHeap() {
        BinaryHeap heap = new BinaryHeap();
        for (int value : new int[]{5, 4, 3, 1, 2}) {
            heap.push(value);
        }
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, heap.drain());
    }

    @Test
    @DisplayName("大顶堆出堆顺序为降序")
    void shouldPopDescendingForMaxHeap() {
        BinaryHeap heap = new BinaryHeap(true);
        assertTrue(heap.isMaxHeap());
        for (int value : new int[]{5, 4, 3, 1, 2}) {
            heap.push(value);
        }
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, heap.drain());
    }

    @Test
    @DisplayName("peek 返回堆顶且不弹出")
    void shouldPeekWithoutRemoving() {
        BinaryHeap heap = new BinaryHeap();
        heap.push(7);
        heap.push(3);
        assertEquals(3, heap.peek());
        assertEquals(2, heap.size());
    }

    @Test
    @DisplayName("O(n) 建堆：乱序数组建堆后出堆为升序")
    void shouldHeapifyInLinearTime() {
        int[] values = {5, 3, 8, 1, 9, 2, 7};
        BinaryHeap heap = new BinaryHeap(values, false);
        assertEquals(values.length, heap.size());
        assertArrayEquals(new int[]{1, 2, 3, 5, 7, 8, 9}, heap.drain());
    }

    @Test
    @DisplayName("大顶堆建堆后出堆为降序")
    void shouldHeapifyMaxHeap() {
        int[] values = {5, 3, 8, 1, 9, 2, 7};
        BinaryHeap heap = new BinaryHeap(values, true);
        assertArrayEquals(new int[]{9, 8, 7, 5, 3, 2, 1}, heap.drain());
    }

    @Test
    @DisplayName("200 个随机数建堆后出堆顺序与排序结果一致")
    void shouldMatchSortedOrderOnRandomInput() {
        Random random = new Random(42);
        int[] values = new int[200];
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(1000) - 500;
        }
        int[] expected = values.clone();
        Arrays.sort(expected);

        BinaryHeap heap = new BinaryHeap(values, false);
        assertArrayEquals(expected, heap.drain());
    }

    @Test
    @DisplayName("逐个 push 与批量建堆得到同样的结果")
    void shouldAgreeBetweenPushAndHeapify() {
        int[] values = {12, 4, 19, 7, 1, 15, 3};
        BinaryHeap byPush = new BinaryHeap();
        byPush.pushAll(values);
        BinaryHeap byHeapify = new BinaryHeap(values, false);
        assertArrayEquals(byPush.drain(), byHeapify.drain());
    }

    @Test
    @DisplayName("越过初始容量后自动扩容")
    void shouldGrowBeyondCapacity() {
        BinaryHeap heap = new BinaryHeap();
        for (int i = 100; i > 0; i--) {
            heap.push(i);
        }
        assertEquals(100, heap.size());
        assertEquals(1, heap.peek());
        assertEquals(100, heap.drain()[99]);
    }

    @Test
    @DisplayName("清空后可继续使用")
    void shouldWorkAfterClear() {
        BinaryHeap heap = new BinaryHeap();
        heap.push(1);
        heap.push(2);
        heap.clear();
        assertTrue(heap.isEmpty());
        heap.push(9);
        assertEquals(9, heap.peek());
    }

    @Test
    @DisplayName("toLevelOrderArray 长度等于 size")
    void shouldExposeLevelOrder() {
        BinaryHeap heap = new BinaryHeap();
        heap.push(3);
        heap.push(1);
        heap.push(2);
        int[] level = heap.toLevelOrderArray();
        assertEquals(3, level.length);
        assertEquals(1, level[0], "堆顶是最小值");
    }
}
