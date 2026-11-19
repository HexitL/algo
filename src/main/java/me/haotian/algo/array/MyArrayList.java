package me.haotian.algo.array;

import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.stream.Stream;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description: 动态数组
 * @Date: 2026-11-17-18:25
 */
public class MyArrayList<T> implements Iterable<T> {
    private Object[] array;
    private int size;
    private int capacity;

    public MyArrayList() {
        this.capacity = 10;
        this.array = new Object[capacity];
        this.size = 0;
    }

    /**
     * 添加元素
     *
     * @param data 元素
     */
    public void add(T data) {
        if (size == capacity) {
            changeCapacity();
        }
        array[size++] = data;
    }

    /**
     * 获取动态数组的长度
     *
     * @return 动态数组长度
     */
    public int size() {
        return size;
    }

    /**
     * 获取对应下标的元素
     *
     * @param index 元素下标
     * @return 元素
     */
    public T get(int index) {
        return (T) array[index];
    }

    /**
     * 删除指定元素
     *
     * @param index 动态数组下标
     */
    public void remove(int index) {
        if (0 < index && index < size - 1) {
            System.arraycopy(array, index + 1, array, index, size - index - 1);
        }
        size--;
    }

    /**
     * 动态数组扩容
     */
    private void changeCapacity() {
        int newCapacity = 2 * capacity;
        Object[] newArray = new Object[newCapacity];
        System.arraycopy(array, 0, newArray, 0, size);
        capacity = newCapacity;
        array = newArray;
    }

    /**
     * 重写toString方法
     *
     * @return 动态数组实际的存储元素
     */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("[");
        for (int i = 0; i < size; i++) {
            if (i == size - 1) {
                s.append(array[i]);
            } else {
                s.append(array[i]).append(", ");
            }
        }
        s.append("]");
        return s.toString();
    }

    /**
     * forEach遍历
     *
     * @param consumer 函数式接口
     */
    public void foreach(Consumer<T> consumer) {
        for (int i = 0; i < size; i++) {
            consumer.accept((T) array[i]);
        }
    }

    /**
     * 迭代器遍历
     *
     * @return 迭代器对象
     */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            int i = 0;

            @Override
            public boolean hasNext() {
                return i < size;
            }

            @Override
            public T next() {
                return (T) array[i++];
            }
        };
    }

    /**
     * Stream流遍历
     *
     * @return Stream流对象
     */
    public Stream<T> stream() {
        return (Stream<T>) Arrays.stream(array, 0, size);
    }
}
