package me.haotian.algo.search;

import me.haotian.algo.array.MyArrayList;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TestArrayList
 *
 * @author lht
 * @since 2026/11/19
 */
public class TestArrayList {
    @Test
    @DisplayName("测试添加元素")
    public void add() {
        MyArrayList<Integer> list = new MyArrayList<>();
        list.add(1);
        list.add(2);
        assertIterableEquals(List.of(1, 2), list);
    }

    @Test
    @DisplayName("测试获取元素")
    public void get() {
        MyArrayList<Integer> list = new MyArrayList<>();
        list.add(1);
        list.add(2);
        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
    }

    @Test
    @DisplayName("测试删除元素")
    public void remove() {
        MyArrayList<Integer> list = new MyArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.remove(2);
        assertIterableEquals(List.of(1, 2, 4, 5), list);
    }

    @Test
    @DisplayName("测试foreach遍历")
    public void foreach() {
        MyArrayList<Integer> list = new MyArrayList<>();
        list.add(1);
        list.add(2);
        list.foreach(System.out::println);
    }

    @Test
    @DisplayName("测试迭代器遍历")
    public void iterator() {
        MyArrayList<Integer> list = new MyArrayList<>();
        list.add(1);
        list.add(2);
        for (Integer data : list) {
            System.out.println(data);
        }
    }

    @Test
    @DisplayName("测试Stream流遍历")
    public void stream() {
        MyArrayList<Integer> list = new MyArrayList<>();
        list.add(1);
        list.add(2);
        list.stream().forEach(System.out::println);
    }

    @Test
    @DisplayName("测试扩容")
    public void grow() {
        MyArrayList<Integer> list = new MyArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(9);
        list.add(10);
        list.add(11);
        assertIterableEquals(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11), list);
    }
}
