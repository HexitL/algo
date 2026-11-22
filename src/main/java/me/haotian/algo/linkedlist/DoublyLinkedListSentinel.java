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
public class DoublyLinkedListSentinel<T> implements Iterable<T> {
    private final Node<T> head;
    private final Node<T> tail;
    private int size;

    public DoublyLinkedListSentinel() {
        this.head = new Node<>(null, null, null);
        this.tail = new Node<>(null, null, null);
        head.last = tail;
        tail.prev = head;
    }

    public void addFirst(T value) {
        insert(0, value);
    }

    public void addLast(T value) {
        Node<T> prev = tail.prev;
        Node<T> node = new Node<>(prev, value, tail);
        prev.last = node;
        tail.prev = node;
        size++;
    }

    public void insert(int index, T value) {
        Node<T> prev = findNode(index - 1);
        if (prev == null) {
            throw illegalIndex(index);
        }
        Node<T> last = prev.last;
        Node<T> node = new Node<>(prev, value, last);
        last.prev = node;
        prev.last = node;
        size++;
    }

    public void removeFirst() {
        remove(0);
    }

    public void removeLast() {
        Node<T> node = tail.prev;
        if (node == head) {
            throw illegalIndex(0);
        }
        Node<T> prev = node.prev;
        prev.last = tail;
        tail.prev = prev;
        size--;
    }

    public void remove(int index) {

        Node<T> prev = findNode(index - 1);
        if (index == size || prev == null) {
            throw illegalIndex(index);
        }
        Node<T> last = prev.last.last;
        prev.last = last;
        last.prev = prev;
        size--;
    }

    public int size() {
        return this.size;
    }

    public T get(int index) {
        Node<T> node = findNode(index);
        if (node == null) {
            throw illegalIndex(index);
        }
        return node.value;
    }

    public void loop(Consumer<T> consumer) {
        Node<T> current = head.last;
        while (current != tail) {
            consumer.accept(current.value);
            current = current.last;
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            Node<T> current = head.last;

            @Override
            public boolean hasNext() {
                return current != tail;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T value = current.value;
                current = current.last;
                return value;
            }
        };
    }

    private Node<T> findNode(int index) {
        if (index > -2 && index < size) {
            Node<T> current;
            if (Math.abs(index + 1) <= Math.abs(size - index)) {
                current = head;
                for (int i = -1; i < index; i++) {
                    current = current.last;
                }
            } else {
                current = tail;
                for (int i = size; i > index; i--) {
                    current = current.prev;
                }
            }
            return current;
        }
        return null;
    }

    private static IllegalArgumentException illegalIndex(int index) {
        return new IllegalArgumentException(String.format("index [%d] 不合法", index));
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
