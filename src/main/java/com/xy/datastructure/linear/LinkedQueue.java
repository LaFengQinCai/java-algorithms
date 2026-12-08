package com.xy.datastructure.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * 手写链式队列（单链表实现）。
 *
 * <p>先进先出（FIFO）。用两个指针维持两端：{@code head} 指向最早入队的节点（出队端），
 * {@code tail} 指向最新入队的节点（入队端）。入队挂在 {@code tail} 后面、出队摘掉
 * {@code head}，两端都是 O(1)，不需要搬移任何元素。
 *
 * <p>与 {@link ArrayStack} 对照可以看出顺序结构的分工：只需要在一端操作就用栈，
 * 需要两端操作就用队列。数组实现队列会麻烦一些（要么搬移、要么用环形数组），
 * 所以这里用链表实现——{@link ArrayDequeImpl} 则演示环形数组的写法。
 *
 * <p>JDK 对照：实际项目里用 {@code java.util.ArrayDeque}，本类只为讲清结构。
 *
 * <p>操作复杂度：{@code enqueue}/{@code dequeue}/{@code peek} 全部 O(1)。
 */
public class LinkedQueue implements Iterable<Integer> {

    private static final class Node {

        int value;

        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    /** 出队端：最早的节点。 */
    private Node head;

    /** 入队端：最新的节点。队列为空时两者同时为 {@code null}。 */
    private Node tail;

    private int size;

    /**
     * 元素个数。
     *
     * @return 队列中元素数量
     */
    public int size() {
        return size;
    }

    /**
     * 是否为空。
     *
     * @return 无元素时为 {@code true}
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * 入队，挂在队尾。
     *
     * @param value 待入队的值
     */
    public void enqueue(int value) {
        Node node = new Node(value);
        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
    }

    /**
     * 出队，摘掉队首。
     *
     * @return 队首元素
     * @throws NoSuchElementException 队列为空时抛出
     */
    public int dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("队列为空");
        }
        int value = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return value;
    }

    /**
     * 查看队首但不弹出。
     *
     * @return 队首元素
     * @throws NoSuchElementException 队列为空时抛出
     */
    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("队列为空");
        }
        return head.value;
    }

    /** 清空队列。 */
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * 导出为数组，顺序为队首到队尾。
     *
     * @return 队首在前的元素数组
     */
    public int[] toArray() {
        int[] result = new int[size];
        int index = 0;
        for (Node node = head; node != null; node = node.next) {
            result[index++] = node.value;
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("[");
        for (Node node = head; node != null; node = node.next) {
            builder.append(node.value);
            if (node.next != null) {
                builder.append(", ");
            }
        }
        return builder.append("] <- 队首在左侧").toString();
    }

    /**
     * 迭代顺序为队首到队尾。
     *
     * @return 迭代器
     */
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {

            private Node current = head;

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
