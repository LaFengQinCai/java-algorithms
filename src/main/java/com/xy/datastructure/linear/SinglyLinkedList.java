package com.xy.datastructure.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * 手写单向链表（带头节点 + 尾指针）。
 *
 * <p><b>C++ 对应</b>：{@code struct Node { int v; Node* next; }} 手写挂链
 * <b>Java 对应</b>：{@code java.util.LinkedList}（那是双向链表，本类只做单向）
 *
 * <p>两个设计要点：
 * <ul>
 *   <li><b>哨兵节点（dummy head）</b>：{@code dummy.next} 才是真正的头节点。
 *       这样「在头部插入/删除」和「在其他位置插入/删除」的代码完全一致，不用特判
 *       {@code head == null}——LeetCode 链表题几乎都靠这个技巧。</li>
 *   <li><b>尾指针 {@code tail}</b>：让 {@code addLast} 变成 O(1)。但 {@code removeLast}
 *       仍要 O(n)，因为单链表找不到前驱——这正是双向链表存在的理由。</li>
 * </ul>
 *
 * <p>操作复杂度：
 * <ul>
 *   <li>{@code addFirst}/{@code addLast} —— O(1)</li>
 *   <li>{@code get}/{@code set}/{@code add(index)}/{@code removeAt} —— O(n)，要顺链走</li>
 *   <li>{@code removeFirst} —— O(1)；{@code removeLast} —— O(n)</li>
 *   <li>{@code reverse} —— O(n) 时间、O(1) 空间</li>
 * </ul>
 */
public class SinglyLinkedList implements Iterable<Integer> {

    /** 链表节点：Java 里没有指针，{@code next} 就是一个引用。 */
    private static final class Node {

        int value;

        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    /** 哨兵节点，其 {@code next} 指向真正的头节点。 */
    private final Node dummy = new Node(0);

    /** 尾节点；链表为空时指向 {@code dummy}。不变量：{@code tail.next == null}。 */
    private Node tail = dummy;

    private int size;

    /**
     * 元素个数。
     *
     * @return 当前节点数量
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
     * 头部插入。
     *
     * @param value 待插入的值
     */
    public void addFirst(int value) {
        Node node = new Node(value);
        node.next = dummy.next;
        dummy.next = node;
        if (tail == dummy) {
            tail = node;
        }
        size++;
    }

    /**
     * 尾部追加。
     *
     * @param value 待追加的值
     */
    public void addLast(int value) {
        Node node = new Node(value);
        tail.next = node;
        tail = node;
        size++;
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
        if (index == size) {
            addLast(value);
            return;
        }
        Node prev = nodeBefore(index);
        Node node = new Node(value);
        node.next = prev.next;
        prev.next = node;
        size++;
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
     * 删除头节点。
     *
     * @return 被删除的值
     * @throws NoSuchElementException 链表为空时抛出
     */
    public int removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("链表为空");
        }
        Node first = dummy.next;
        dummy.next = first.next;
        if (dummy.next == null) {
            tail = dummy;
        }
        size--;
        return first.value;
    }

    /**
     * 删除尾节点。单链表需要先找到前驱，因此是 O(n)。
     *
     * @return 被删除的值
     * @throws NoSuchElementException 链表为空时抛出
     */
    public int removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("链表为空");
        }
        Node prev = dummy;
        while (prev.next.next != null) {
            prev = prev.next;
        }
        int removed = prev.next.value;
        prev.next = null;
        tail = prev;
        size--;
        return removed;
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
        Node prev = nodeBefore(index);
        Node target = prev.next;
        prev.next = target.next;
        if (target == tail) {
            tail = prev;
        }
        size--;
        return target.value;
    }

    /**
     * 原地反转链表：三指针逐个把 {@code next} 掉头。
     *
     * @return 便于链式调用的 {@code this}
     */
    public SinglyLinkedList reverse() {
        Node prev = null;
        Node current = dummy.next;
        Node oldHead = current;
        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        dummy.next = prev;
        tail = (prev == null) ? dummy : oldHead;
        return this;
    }

    /**
     * 查找值首次出现的下标。
     *
     * @param value 待查找的值
     * @return 下标；不存在返回 -1
     */
    public int indexOf(int value) {
        Node node = dummy.next;
        int index = 0;
        while (node != null) {
            if (node.value == value) {
                return index;
            }
            node = node.next;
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

    /** 清空链表。 */
    public void clear() {
        dummy.next = null;
        tail = dummy;
        size = 0;
    }

    /**
     * 导出为数组。
     *
     * @return 节点值按链表顺序组成的数组
     */
    public int[] toArray() {
        int[] result = new int[size];
        Node node = dummy.next;
        int index = 0;
        while (node != null) {
            result[index++] = node.value;
            node = node.next;
        }
        return result;
    }

    private Node nodeAt(int index) {
        Node node = dummy.next;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }

    private Node nodeBefore(int index) {
        Node node = dummy;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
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
        for (Node node = dummy.next; node != null; node = node.next) {
            builder.append(node.value);
            if (node.next != null) {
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

            private Node current = dummy.next;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public Integer next() {
                if (current == null) {
                    throw new NoSuchElementException();
                }
                int value = current.value;
                current = current.next;
                return value;
            }
        };
    }
}
