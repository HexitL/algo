package me.haotian.algo.queue;

import java.util.Iterator;

/**
 * PriorityQueue1
 *
 * @author lht
 * @since 2026/12/11
 */
public class PriorityQueue1<E extends Priority> implements Queue<E>, Iterable<E> {
    private Priority[] array;
    private int size;

    public PriorityQueue1(int capacity) {
        this.array = new Priority[capacity];
    }

    @Override
    public boolean offer(E value) {
        if (isFull()) {
            return false;
        }
        array[size++] = value;
        return true;
    }

    @Override
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        int index = findPriority(array);
        E value = (E) array[index];
        for (int i = index; i < array.length - 1; i++) {
            array[i] = array[i + 1];
        }
        array[--size] = null;
        return value;
    }

    @Override
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return (E) array[findPriority(array)];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean isFull() {
        return size == array.length;
    }

    private int findPriority(Priority[] array) {
        int max = 0;
        for (int i = 1; i < size; i++) {
            if (array[max].priority() < array[i].priority()) {
                max = i;
            }
        }
        return max;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<>() {
            int p = 0;

            @Override
            public boolean hasNext() {
                return p != size;
            }

            @Override
            public E next() {
                return (E) array[p++];
            }
        };
    }
}
