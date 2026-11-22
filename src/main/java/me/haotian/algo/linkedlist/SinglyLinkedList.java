package me.haotian.algo.linkedlist;

import java.util.Iterator;
import java.util.function.Consumer;

/**
 * SinglyLinkedList
 *
 * @author lht
 * @since 2026/11/19
 */
public class SinglyLinkedList<T> implements Iterable<T> {
    private Node<T> head;

    public void addFirst(T value) {
        head = new Node<>(value, head);
    }

    public void addLast(T value) {
        Node<T> node = findLast();
        if (node == null) {
            addFirst(value);
            return;
        }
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
        if (index == 0) {
            addFirst(value);
            return;
        }
        Node<T> prev = findNode(index - 1);
        if (prev == null) {
            throw illegalIndex(index);
        }
        prev.next = new Node<>(value, prev.next);
    }

    public void removeFirst() {
        if (head == null) {
            throw illegalIndex(0);
        }
        head = head.next;
    }

    public void remove(int index) {
        if (index == 0) {
            removeFirst();
            return;
        }
        Node<T> prev = findNode(index - 1);
        if (prev == null || prev.next == null) {
            throw illegalIndex(index);
        }
        prev.next = prev.next.next;
    }

    public void loop1(Consumer<T> consumer) {
        Node<T> current = head;
        while (current != null) {
            consumer.accept(current.value);
            current = current.next;
        }
    }

    public void loop2(Consumer<T> consumer) {
        for (Node<T> current = head; current != null; current = current.next) {
            consumer.accept(current.value);
        }
    }

    public void loop3(Consumer<T> before, Consumer<T> after) {
        recursion(head, before, after);
    }

    private void recursion(Node<T> node, Consumer<T> before, Consumer<T> after) {
        if (node == null) {
            return;
        }
        before.accept(node.value);
        recursion(node.next, before, after);
        after.accept(node.value);
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            Node<T> current = head;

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
        if (head == null) {
            return null;
        }
        Node<T> current = head;
        while (current.next != null) {
            current = current.next;
        }
        return current;
    }

    private Node<T> findNode(int index) {
        int i = 0;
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
