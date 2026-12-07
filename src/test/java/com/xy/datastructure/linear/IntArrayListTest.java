package com.xy.datastructure.linear;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link IntArrayList} 的单元测试。
 */
@DisplayName("IntArrayList 手写动态数组")
class IntArrayListTest {

    @Test
    @DisplayName("新建时为空")
    void shouldStartEmpty() {
        IntArrayList list = new IntArrayList();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        assertArrayEquals(new int[0], list.toArray());
    }

    @Test
    @DisplayName("初始容量为负抛 IllegalArgumentException")
    void shouldRejectNegativeCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new IntArrayList(-1));
    }

    @Test
    @DisplayName("尾部追加保持顺序，越过初始容量后仍正确（验证扩容）")
    void shouldAppendAndGrowBeyondCapacity() {
        IntArrayList list = new IntArrayList(2);
        for (int i = 0; i < 200; i++) {
            list.add(i * 3);
        }
        assertEquals(200, list.size());
        for (int i = 0; i < 200; i++) {
            assertEquals(i * 3, list.get(i));
        }
        assertArrayEquals(new int[]{0, 3, 6}, new int[]{list.get(0), list.get(1), list.get(2)});
    }

    @Test
    @DisplayName("add(index) 插入后其后元素整体右移")
    void shouldInsertAndShiftRight() {
        IntArrayList list = new IntArrayList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(1, 99);
        assertArrayEquals(new int[]{1, 99, 2, 3}, list.toArray());
        list.add(0, 7);
        assertArrayEquals(new int[]{7, 1, 99, 2, 3}, list.toArray());
        list.add(list.size(), 8);
        assertArrayEquals(new int[]{7, 1, 99, 2, 3, 8}, list.toArray());
    }

    @Test
    @DisplayName("set 返回旧值")
    void shouldReturnOldValueOnSet() {
        IntArrayList list = new IntArrayList();
        list.add(5);
        assertEquals(5, list.set(0, 6));
        assertEquals(6, list.get(0));
    }

    @Test
    @DisplayName("removeAt 后其后元素整体左移，size 减一")
    void shouldShiftLeftOnRemove() {
        IntArrayList list = new IntArrayList();
        for (int i = 1; i <= 5; i++) {
            list.add(i);
        }
        assertEquals(3, list.removeAt(2));
        assertArrayEquals(new int[]{1, 2, 4, 5}, list.toArray());
        assertEquals(5, list.removeAt(3));
        assertArrayEquals(new int[]{1, 2, 4}, list.toArray());
    }

    @Test
    @DisplayName("removeValue 只删除第一个匹配项")
    void shouldRemoveFirstMatchOnly() {
        IntArrayList list = new IntArrayList();
        list.add(1);
        list.add(2);
        list.add(1);
        assertTrue(list.removeValue(1));
        assertArrayEquals(new int[]{2, 1}, list.toArray());
        assertFalse(list.removeValue(42));
    }

    @Test
    @DisplayName("下标越界抛 IndexOutOfBoundsException")
    void shouldThrowOnIllegalIndex() {
        IntArrayList list = new IntArrayList();
        list.add(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set(1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> list.removeAt(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(2, 0));
    }

    @Test
    @DisplayName("支持 for-each 遍历")
    void shouldSupportForEach() {
        IntArrayList list = new IntArrayList();
        for (int i = 1; i <= 5; i++) {
            list.add(i);
        }
        int sum = 0;
        for (int value : list) {
            sum += value;
        }
        assertEquals(15, sum);
    }

    @Test
    @DisplayName("遍历期间修改结构会触发 fail-fast")
    void shouldFailFastWhenModifiedDuringIteration() {
        IntArrayList list = new IntArrayList();
        list.add(1);
        list.add(2);
        Iterator<Integer> iterator = list.iterator();
        iterator.next();
        list.add(3);
        assertThrows(ConcurrentModificationException.class, iterator::next);
    }

    @Test
    @DisplayName("indexOf 找不到返回 -1，clear 后可复用")
    void shouldResetAfterClear() {
        IntArrayList list = new IntArrayList();
        list.add(1);
        list.add(2);
        assertEquals(-1, list.indexOf(99));
        assertEquals(1, list.indexOf(2));
        list.clear();
        assertTrue(list.isEmpty());
        assertArrayEquals(new int[0], list.toArray());
        list.add(7);
        assertArrayEquals(new int[]{7}, list.toArray());
    }

    @Test
    @DisplayName("toString 输出标准形式")
    void shouldPrintLikeList() {
        IntArrayList list = new IntArrayList();
        list.add(1);
        list.add(2);
        assertEquals("[1, 2]", list.toString());
    }
}
