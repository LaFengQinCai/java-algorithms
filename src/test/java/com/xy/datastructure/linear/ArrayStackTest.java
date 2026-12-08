package com.xy.datastructure.linear;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link ArrayStack} 的单元测试。
 */
@DisplayName("ArrayStack 手写顺序栈")
class ArrayStackTest {

    @Test
    @DisplayName("新建时为空，pop / peek 抛 NoSuchElementException")
    void shouldStartEmpty() {
        ArrayStack stack = new ArrayStack();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
        assertThrows(NoSuchElementException.class, stack::pop);
        assertThrows(NoSuchElementException.class, stack::peek);
    }

    @Test
    @DisplayName("初始容量为负抛 IllegalArgumentException")
    void shouldRejectNegativeCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new ArrayStack(-1));
    }

    @Test
    @DisplayName("后进先出：pop 顺序与 push 相反")
    void shouldBeLifo() {
        ArrayStack stack = new ArrayStack();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        assertEquals(3, stack.pop());
        assertEquals(2, stack.pop());
        assertEquals(1, stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    @DisplayName("peek 不弹出元素")
    void shouldPeekWithoutRemoving() {
        ArrayStack stack = new ArrayStack();
        stack.push(9);
        assertEquals(9, stack.peek());
        assertEquals(9, stack.peek());
        assertEquals(1, stack.size());
    }

    @Test
    @DisplayName("越过初始容量后自动扩容")
    void shouldGrowBeyondCapacity() {
        ArrayStack stack = new ArrayStack(2);
        for (int i = 0; i < 100; i++) {
            stack.push(i);
        }
        assertEquals(100, stack.size());
        for (int i = 99; i >= 0; i--) {
            assertEquals(i, stack.pop());
        }
        assertTrue(stack.isEmpty());
    }

    @Test
    @DisplayName("toArray 顺序为栈底到栈顶")
    void shouldExportBottomToTop() {
        ArrayStack stack = new ArrayStack();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        assertArrayEquals(new int[]{1, 2, 3}, stack.toArray());
    }

    @Test
    @DisplayName("清空后可继续使用")
    void shouldWorkAfterClear() {
        ArrayStack stack = new ArrayStack();
        stack.push(1);
        stack.push(2);
        stack.clear();
        assertTrue(stack.isEmpty());
        stack.push(7);
        assertEquals(7, stack.pop());
    }

    @Test
    @DisplayName("for-each 迭代顺序为栈底到栈顶")
    void shouldSupportForEach() {
        ArrayStack stack = new ArrayStack();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        StringBuilder builder = new StringBuilder();
        for (int value : stack) {
            builder.append(value);
        }
        assertEquals("123", builder.toString());
    }

    @Test
    @DisplayName("toString 标注栈顶方向")
    void shouldPrintWithTopMarker() {
        ArrayStack stack = new ArrayStack();
        stack.push(1);
        stack.push(2);
        assertEquals("[1, 2] <- 栈顶在右侧", stack.toString());
    }
}
