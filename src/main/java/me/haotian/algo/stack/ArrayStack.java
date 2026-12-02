package me.haotian.algo.stack;

import java.util.Iterator;

/**
 * ArrayStack
 *
 * @author lht
 * @since 2026/11/30
 */
public class ArrayStack<E> implements Stack<E>, Iterable<E> {
    private final E[] array;
    private int size;

    @SuppressWarnings("all")
    public ArrayStack(int capacity) {
        this.array = (E[]) new Object[capacity];
    }

    @Override
    public boolean push(E value) {
        if (isFull()) {
            return false;
        }
        array[size++] = value;
        return true;
    }

    @Override
    public E pop() {
        if (isEmpty()) {
            return null;
        }
        return array[--size];
    }

    @Override
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return array[size - 1];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean isFull() {
        return size == array.length;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<>() {
            int p = size;

            @Override
            public boolean hasNext() {
                return p > 0;
            }

            @Override
            public E next() {
                return array[--p];
            }
        };
    }
}
