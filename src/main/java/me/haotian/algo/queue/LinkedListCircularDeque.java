package me.haotian.algo.queue;

import java.util.Iterator;

/**
 * LinkedListCircularDeque
 *
 * @author lht
 * @since 2026/12/3
 */
public class LinkedListCircularDeque<E> implements Deque<E>, Iterable<E> {
    private final Node<E> sentinel = new Node<>(null, null, null);
    private int capacity = Integer.MAX_VALUE;
    private int size;

    {
        sentinel.next = sentinel;
        sentinel.prev = sentinel;
    }

    public LinkedListCircularDeque() {
    }

    public LinkedListCircularDeque(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public boolean offerFirst(E value) {
        if (isFull()) {
            return false;
        }
        Node<E> node = new Node<>(sentinel, value, sentinel.next);
        sentinel.next.prev = node;
        sentinel.next = node;
        size++;
        return true;
    }

    @Override
    public boolean offerLast(E value) {
        if (isFull()) {
            return false;
        }
        Node<E> node = new Node<>(sentinel.prev, value, sentinel);
        sentinel.prev.next = node;
        sentinel.prev = node;
        size++;
        return true;
    }

    @Override
    public E pollFirst() {
        if (isEmpty()) {
            return null;
        }
        E value = sentinel.next.value;
        sentinel.next = sentinel.next.next;
        sentinel.next.prev = sentinel;
        size--;
        return value;
    }

    @Override
    public E pollLast() {
        if (isEmpty()) {
            return null;
        }
        E value = sentinel.prev.value;
        sentinel.prev = sentinel.prev.prev;
        sentinel.prev.next = sentinel;
        size--;
        return value;
    }

    @Override
    public E peekFirst() {
        if (isEmpty()) {
            return null;
        }
        return sentinel.next.value;
    }

    @Override
    public E peekLast() {
        if (isEmpty()) {
            return null;
        }
        return sentinel.prev.value;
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
            Node<E> p = sentinel.next;

            @Override
            public boolean hasNext() {
                return p != sentinel;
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
