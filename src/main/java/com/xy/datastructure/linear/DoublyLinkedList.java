package com.xy.datastructure.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * 手写双向链表（头尾双哨兵）。
 *
 * <p>与 {@link SinglyLinkedList} 的唯一结构差异：每个节点多存一个 {@code prev} 引用。
 * 换来两件能力——从尾节点倒着走、删除已知节点不必先找前驱，于是
 * {@code removeLast} 从 O(n) 降到 O(1)。
 *
 * <p>JDK 对照：{@code java.util.LinkedList} 就是双向链表，本类结构与其一致。
 *
 * <p>操作复杂度：
 * <ul>
 *   <li>{@code addFirst} / {@code addLast} / {@code removeFirst} / {@code removeLast} —— O(1)</li>
 *   <li>按下标 {@code get} / {@code set} / {@code add} / {@code removeAt} —— O(n)，
 *       但总是从较近的一端开始走，平均约走 n/4 步</li>
 * </ul>
 */
public class DoublyLinkedList implements Iterable<Integer> {

    private static final class Node {

        int value;

        Node prev;

        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    /** 头部哨兵，{@code head.next} 才是第一个元素。 */
    private final Node head = new Node(0);

    /** 尾部哨兵，{@code tail.prev} 才是最后一个元素。 */
    private final Node tail = new Node(0);

    private int size;

    /** 创建空链表。 */
    public DoublyLinkedList() {
        head.next = tail;
        tail.prev = head;
    }

    /**
     * 元素个数。
     *
     * @return 节点数量
     */
    public int size() {
        return size;
    }

    /**
     * 是否为空。
     *
     * @return 无节点时为 {@code true}
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * 头部插入，O(1)。
     *
     * @param value 待插入的值
     */
    public void addFirst(int value) {
        insertAfter(head, value);
    }

    /**
     * 尾部追加，O(1)。
     *
     * @param value 待追加的值
     */
    public void addLast(int value) {
        insertAfter(tail.prev, value);
    }

    /**
     * 在指定位置插入。
     *
     * @param index 插入位置，取值范围 {@code [0, size]}
     * @param value 待插入的值
     * @throws IndexOutOfBoundsException 下标越界时抛出
     */
    public void add(int index, int value) {
        checkPositionIndex(index);
        insertAfter(nodeAt(index).prev, value);
    }

    /**
     * 读取指定位置的元素。
     *
     * @param index 下标，取值范围 {@code [0, size)}
     * @return 该位置的元素
     * @throws IndexOutOfBoundsException 下标越界时抛出
     */
    public int get(int index) {
        checkElementIndex(index);
        return nodeAt(index).value;
    }

    /**
     * 修改指定位置的元素。
     *
     * @param index 下标，取值范围 {@code [0, size)}
     * @param value 新值
     * @return 被替换掉的旧值
     * @throws IndexOutOfBoundsException 下标越界时抛出
     */
    public int set(int index, int value) {
        checkElementIndex(index);
        Node node = nodeAt(index);
        int old = node.value;
        node.value = value;
        return old;
    }

    /**
     * 删除头节点，O(1)。
     *
     * @return 被删除的值
     * @throws NoSuchElementException 链表为空时抛出
     */
    public int removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("链表为空");
        }
        return unlink(head.next);
    }

    /**
     * 删除尾节点，O(1)——这是双向链表相对单链表的核心优势。
     *
     * @return 被删除的值
     * @throws NoSuchElementException 链表为空时抛出
     */
    public int removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("链表为空");
        }
        return unlink(tail.prev);
    }

    /**
     * 删除指定位置的节点。
     *
     * @param index 下标，取值范围 {@code [0, size)}
     * @return 被删除的值
     * @throws IndexOutOfBoundsException 下标越界时抛出
     */
    public int removeAt(int index) {
        checkElementIndex(index);
        return unlink(nodeAt(index));
    }

    /**
     * 查找值首次出现的下标。
     *
     * @param value 待查找的值
     * @return 下标；不存在返回 -1
     */
    public int indexOf(int value) {
        int index = 0;
        for (Node node = head.next; node != tail; node = node.next) {
            if (node.value == value) {
                return index;
            }
            index++;
        }
        return -1;
    }

    /**
     * 是否包含某个值。
     *
     * @param value 待查找的值
     * @return 存在返回 {@code true}
     */
    public boolean contains(int value) {
        return indexOf(value) >= 0;
    }

    /** 清空链表，两个哨兵重新互指。 */
    public void clear() {
        head.next = tail;
        tail.prev = head;
        size = 0;
    }

    /**
     * 正向导出为数组。
     *
     * @return 从头到尾的元素值
     */
    public int[] toArray() {
        int[] result = new int[size];
        int index = 0;
        for (Node node = head.next; node != tail; node = node.next) {
            result[index++] = node.value;
        }
        return result;
    }

    /**
     * 反向导出为数组，用于验证 {@code prev} 链是否正确。
     *
     * @return 从尾到头的元素值
     */
    public int[] toReversedArray() {
        int[] result = new int[size];
        int index = 0;
        for (Node node = tail.prev; node != head; node = node.prev) {
            result[index++] = node.value;
        }
        return result;
    }

    private void insertAfter(Node node, int value) {
        Node newNode = new Node(value);
        newNode.prev = node;
        newNode.next = node.next;
        node.next.prev = newNode;
        node.next = newNode;
        size++;
    }

    private int unlink(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;
        return node.value;
    }

    /**
     * 定位第 index 个节点；{@code index == size} 时返回 tail 哨兵。
     * 从较近的一端出发，避免长链表下总走一遍。
     */
    private Node nodeAt(int index) {
        if (index < size / 2) {
            Node current = head.next;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
            return current;
        }
        Node current = tail;
        for (int i = size; i > index; i--) {
            current = current.prev;
        }
        return current;
    }

    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
    }

    private void checkPositionIndex(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("[");
        for (Node node = head.next; node != tail; node = node.next) {
            builder.append(node.value);
            if (node.next != tail) {
                builder.append(", ");
            }
        }
        return builder.append(']').toString();
    }

    /**
     * 支持 for-each 的迭代器。
     *
     * @return 迭代器
     */
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {

            private Node current = head.next;

            @Override
            public boolean hasNext() {
                return current != tail;
            }

            @Override
            public Integer next() {
                if (current == tail) {
                    throw new NoSuchElementException();
                }
                int value = current.value;
                current = current.next;
                return value;
            }
        };
    }
}
