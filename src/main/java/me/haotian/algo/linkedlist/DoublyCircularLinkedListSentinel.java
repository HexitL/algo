package me.haotian.algo.linkedlist;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Consumer;

/**
 * DoublyLinkedListSentinel
 *
 * @author lht
 * @since 2026/11/20
 */
public class DoublyCircularLinkedListSentinel<T> implements Iterable<T> {
    private final Node<T> sentinel;

    public DoublyCircularLinkedListSentinel() {
        this.sentinel = new Node<>(null, null, null);
        sentinel.last = sentinel;
        sentinel.prev = sentinel;
    }

    public void addFirst(T value) {
        Node<T> last = sentinel.last;
        Node<T> node = new Node<>(sentinel, value, last);
        last.prev = node;
        sentinel.last = node;
    }

    public void addLast(T value) {
        Node<T> prev = sentinel.prev;
        Node<T> node = new Node<>(prev, value, sentinel);
        prev.last = node;
        sentinel.prev = node;
    }

    public void removeFirst() {
        Node<T> node = sentinel.last;
        if (node == sentinel) {
            throw new IllegalArgumentException("非法");
        }
        Node<T> prev = node.prev;
        Node<T> last = node.last;
        prev.last = last;
        last.prev = prev;
    }

    public void removeLast() {
        Node<T> node = sentinel.prev;
        if (node == sentinel) {
            throw new IllegalArgumentException("非法");
        }
        Node<T> prev = node.prev;
        Node<T> last = node.last;
        prev.last = last;
        last.prev = prev;
    }

    public void removeByValue(T value) {
        Node<T> node = findByValue(value);
        if (node == null) {
            return;
        }
        Node<T> prev = node.prev;
        Node<T> last = node.last;
        prev.last = last;
        last.prev = prev;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            Node<T> current = sentinel.last;

            @Override
            public boolean hasNext() {
                return current != sentinel;
            }

            @Override
            public T next() {
                T value = current.value;
                current = current.last;
                return value;
            }
        };
    }

    private Node<T> findByValue(T value) {
        Node<T> current = sentinel.last;
        while (current != sentinel) {
            if (current.value == value) {
                return current;
            }
            current = current.last;
        }
        return null;
    }

    private static class Node<T> {
        Node<T> prev;
        T value;
        Node<T> last;

        Node(Node<T> prev, T value, Node<T> last) {
            this.prev = prev;
            this.value = value;
            this.last = last;
        }
    }
}
