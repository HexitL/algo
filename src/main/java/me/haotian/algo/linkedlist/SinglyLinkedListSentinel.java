package me.haotian.algo.linkedlist;

import java.util.Iterator;
import java.util.function.Consumer;

/**
 * SinglyLinkedListSentinel
 *
 * @author lht
 * @since 2026/11/20
 */
public class SinglyLinkedListSentinel<T> implements Iterable<T> {
    private final Node<T> head = new Node<>(null, null);

    public void addFirst(T value) {
        insert(0, value);
    }

    public void addLast(T value) {
        Node<T> node = findLast();
        node.next = new Node<>(value, null);
    }

    public T get(int index) {
        Node<T> node = findNode(index);
        if (node == null) {
            throw illegalIndex(index);
        }
        return node.value;
    }

    public void insert(int index, T value) {
        Node<T> prev = findNode(index - 1);
        if (prev == null) {
            throw illegalIndex(index);
        }
        prev.next = new Node<>(value, prev.next);
    }

    public void removeFirst() {
        remove(0);
    }

    public void remove(int index) {
        Node<T> prev = findNode(index - 1);
        if (prev == null || prev.next == null) {
            throw illegalIndex(index);
        }
        prev.next = prev.next.next;
    }

    public void loop1(Consumer<T> consumer) {
        Node<T> current = head.next;
        while (current != null) {
            consumer.accept(current.value);
            current = current.next;
        }
    }

    public void loop2(Consumer<T> consumer) {
        for (Node<T> current = head.next; current != null; current = current.next) {
            consumer.accept(current.value);
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            Node<T> current = head.next;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                T value = current.value;
                current = current.next;
                return value;
            }
        };
    }

    private Node<T> findLast() {
        Node<T> current = head;
        while (current.next != null) {
            current = current.next;
        }
        return current;
    }

    private Node<T> findNode(int index) {
        int i = -1;
        for (Node<T> current = head; current != null; current = current.next, i++) {
            if (index == i) {
                return current;
            }
        }
        return null;
    }

    private static IllegalArgumentException illegalIndex(int index) {
        return new IllegalArgumentException(String.format("index [%d] 不合法", index));
    }

    private static class Node<T> {
        T value;
        Node<T> next;

        Node(T value, Node<T> node) {
            this.value = value;
            this.next = node;
        }
    }
}
