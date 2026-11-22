package me.haotian.algo.search;

import me.haotian.algo.linkedlist.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TestLinkedList
 *
 * @author lht
 * @since 2026/11/19
 */
public class TestLinkedList {
    @Test
    @DisplayName("测试从末尾添加节点")
    public void addLast() {
        DoublyLinkedListSentinel<Integer> list = new DoublyLinkedListSentinel<>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.loop(System.out::println);
    }

    @Test
    @DisplayName("测试从开头添加节点")
    public void addFirst() {
        DoublyLinkedListSentinel<Integer> list = new DoublyLinkedListSentinel<>();
        list.addFirst(1);
        list.addFirst(2);
        list.addFirst(3);
        list.addFirst(4);
        list.loop(System.out::println);
    }

    @Test
    @DisplayName("测试获取元素")
    public void get() {
        SinglyLinkedListSentinel<Integer> list = new SinglyLinkedListSentinel<>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        assertEquals(4, list.get(3));
        assertThrows(IllegalArgumentException.class, () -> list.get(4));
    }

    @Test
    @DisplayName("测试插入元素")
    public void insert() {
        DoublyLinkedListSentinel<Integer> list = new DoublyLinkedListSentinel<>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(4);
        list.addLast(5);
        list.insert(4, 3);
        list.loop(System.out::println);
    }

    @Test
    @DisplayName("测试删除元素")
    public void remove() {
        DoublyCircularLinkedListSentinel<Integer> list = new DoublyCircularLinkedListSentinel<>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.removeFirst();
        for (Integer data : list) {
            System.out.println(data);
        }
        list.removeByValue(5);
        assertIterableEquals(List.of(2, 3, 4), list);
    }

    @Test
    @DisplayName("测试递归遍历")
    public void recursion() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.loop3(System.out::println, System.out::println);
    }
}
