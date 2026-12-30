package me.haotian.algo.queue;

import java.util.Iterator;

/**
 * PriorityQueue4
 *
 * @author lht
 * @since 2026/12/15
 */
public class PriorityQueue4<E extends Priority> implements Queue<E>, Iterable<E> {
    private Priority[] array;
    private int size;

    public PriorityQueue4(int capacity) {
        this.array = new Priority[capacity];
    }

    @Override
    public boolean offer(E value) {
        if (isFull()) {
            return false;
        }
        int child = size++;
        int parent = (child - 1) / 2;
        while (child > 0 && array[parent].priority() < value.priority()) {
            array[child] = array[parent];
            child = parent;
            parent = (child - 1) / 2;
        }
        array[child] = value;
        return true;
    }

    @Override
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        Priority value = array[0];
        swap(0, size - 1);
        size--;
        array[size] = null;
        down(0);
        return (E) value;
    }

    private void swap(int i, int j) {
        Priority temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    private void down(int parent) {
        int left = (2 * parent) + 1;
        int right = left + 1;
        int max = parent;
        if (left < size && array[left].priority() >= array[max].priority()) {
            max = left;
        }
        if (right < size && array[right].priority() >= array[max].priority()) {
            max = right;
        }
        if (max != parent) {
            swap(parent, max);
            down(max);
        }
    }

    @Override
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return (E) array[0];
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
