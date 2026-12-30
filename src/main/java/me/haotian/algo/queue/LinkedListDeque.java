package me.haotian.algo.queue;

import java.util.Iterator;

/**
 * LinkedListDeque
 *
 * @author lht
 * @since 2026/12/2
 */
public class LinkedListDeque<E> implements Deque<E>, Iterable<E> {
    private final Node<E> head = new Node<>(null, null, null);
    private final Node<E> tail = new Node<>(null, null, null);
    private int capacity = Integer.MAX_VALUE;
    private int size;

    {
        head.prev = tail;
        head.next = tail;
        tail.prev = head;
        tail.next = head;
    }

    public LinkedListDeque() {
    }

    public LinkedListDeque(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public boolean offerFirst(E value) {
        if (isFull()) {
            return false;
        }
        Node<E> node = new Node<>(head, value, head.next);
        head.next.prev = node;
        head.next = node;
        size++;
        return true;
    }

    @Override
    public boolean offerLast(E value) {
        if (isFull()) {
            return false;
        }
        Node<E> node = new Node<>(tail.prev, value, tail);
        tail.prev.next = node;
        tail.prev = node;
        size++;
        return true;
    }

    @Override
    public E pollFirst() {
        if (isEmpty()) {
            return null;
        }
        E value = head.next.value;
        head.next.next.prev = head;
        head.next = head.next.next;
        size--;
        return value;
    }

    @Override
    public E pollLast() {
        if (isEmpty()) {
            return null;
        }
        E value = tail.prev.value;
        tail.prev.prev.next = tail;
        tail.prev = tail.prev.prev;
        size--;
        return value;
    }

    @Override
    public E peekFirst() {
        if (isEmpty()) {
            return null;
        }
        return head.next.value;
    }

    @Override
    public E peekLast() {
        if (isEmpty()) {
            return null;
        }
        return tail.prev.value;
    }

    @Override
    public boolean isFull() {
        return size == capacity;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<>() {
            Node<E> p = head.next;

            @Override
            public boolean hasNext() {
                return p != tail;
            }

            @Override
            public E next() {
                E value = p.value;
                p = p.next;
                return value;
            }
        };
    }

    private static class Node<E> {
        Node<E> prev;
        E value;
        Node<E> next;

        Node(Node<E> prev, E value, Node<E> next) {
            this.prev = prev;
            this.value = value;
            this.next = next;
        }
    }
}
