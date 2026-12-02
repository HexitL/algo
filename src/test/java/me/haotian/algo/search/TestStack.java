package me.haotian.algo.search;

import me.haotian.algo.queue.Queue;
import me.haotian.algo.stack.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TestStack
 *
 * @author lht
 * @since 2026/11/30
 */
public class TestStack {
    @Test
    @DisplayName("测试单向链表实现栈")
    public void linkedListStack() {
        LinkedListStack<Integer> queue = new LinkedListStack<>(4);
        assertTrue(queue.push(1));
        assertTrue(queue.push(2));
        assertTrue(queue.push(3));
        assertTrue(queue.push(4));
        assertFalse(queue.push(5));
        assertEquals(4, queue.peek());
        assertEquals(4, queue.pop());
        assertEquals(3, queue.peek());
        assertEquals(3, queue.pop());
        assertEquals(2, queue.peek());
        assertEquals(2, queue.pop());
        assertEquals(1, queue.peek());
        assertEquals(1, queue.pop());
        assertTrue(queue.push(1));
        assertTrue(queue.push(2));
        assertTrue(queue.push(3));
        assertTrue(queue.push(4));
        assertIterableEquals(List.of(4, 3, 2, 1), queue);
    }

    @Test
    @DisplayName("测试数组实现栈")
    public void arrayStack() {
        ArrayStack<Integer> stack = new ArrayStack<>(4);
        assertTrue(stack.push(1));
        assertTrue(stack.push(2));
        assertTrue(stack.push(3));
        assertTrue(stack.push(4));
        assertFalse(stack.push(5));
        assertEquals(4, stack.peek());
        assertEquals(4, stack.pop());
        assertEquals(3, stack.peek());
        assertEquals(3, stack.pop());
        assertEquals(2, stack.peek());
        assertEquals(2, stack.pop());
        assertEquals(1, stack.peek());
        assertEquals(1, stack.pop());
        assertIterableEquals(List.of(), stack);
    }

}
