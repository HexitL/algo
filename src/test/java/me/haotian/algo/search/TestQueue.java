package me.haotian.algo.search;

import me.haotian.algo.queue.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TestQueue
 *
 * @author lht
 * @since 2026/11/27
 */
public class TestQueue {
    @Test
    @DisplayName("测试尾部插入元素")
    public void offer() {
        LinkedListQueue<Integer> queue = new LinkedListQueue<>();
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        queue.offer(4);
        queue.offer(5);
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.peek());
        for (Integer data : queue) {
            System.out.println(data);
        }
    }

    @Test
    @DisplayName("测试环形数组实现队列")
    public void arrayQueue() {
        ArrayQueue2<Integer> queue = new ArrayQueue2<>(4);
        assertTrue(queue.offer(1));
        assertTrue(queue.offer(2));
        assertTrue(queue.offer(3));
        assertTrue(queue.offer(4));
        assertEquals(1, queue.peek());
        assertEquals(1, queue.poll());
        assertEquals(2, queue.peek());
        assertEquals(2, queue.poll());
        assertEquals(3, queue.peek());
        assertEquals(3, queue.poll());
        assertEquals(4, queue.peek());
        assertEquals(4, queue.poll());
        assertTrue(queue.offer(1));
        assertTrue(queue.offer(2));
        assertTrue(queue.offer(3));
        assertTrue(queue.offer(4));
        assertIterableEquals(List.of(1, 2, 3, 4), queue);
    }

    @Test
    @DisplayName("测试双向链表实现双向队列")
    public void linkedListDeque() {
        LinkedListDeque<Integer> deque = new LinkedListDeque<>(4);
        assertTrue(deque.offerFirst(1));
        assertTrue(deque.offerFirst(2));
        assertTrue(deque.offerFirst(3));
        assertTrue(deque.offerFirst(4));
        assertEquals(1, deque.peekLast());
        assertEquals(1, deque.pollLast());
        assertEquals(2, deque.peekLast());
        assertEquals(2, deque.pollLast());
        assertEquals(3, deque.peekLast());
        assertEquals(3, deque.pollLast());
        assertEquals(4, deque.peekLast());
        assertEquals(4, deque.pollLast());
        assertTrue(deque.offerLast(1));
        assertTrue(deque.offerLast(2));
        assertTrue(deque.offerLast(3));
        assertTrue(deque.offerLast(4));
        assertIterableEquals(List.of(1, 2, 3, 4), deque);
        assertEquals(4, deque.pollLast());
        assertEquals(1, deque.pollFirst());
        assertEquals(2, deque.pollFirst());
        assertEquals(3, deque.pollLast());
        assertIterableEquals(List.of(), deque);
    }

    @Test
    @DisplayName("测试双向环形链表实现双向队列")
    public void linkedListCircularDeque() {
        LinkedListCircularDeque<Integer> deque = new LinkedListCircularDeque<>(4);
        assertTrue(deque.offerFirst(1));
        assertTrue(deque.offerFirst(2));
        assertTrue(deque.offerFirst(3));
        assertTrue(deque.offerFirst(4));
        assertEquals(1, deque.peekLast());
        assertEquals(1, deque.pollLast());
        assertEquals(2, deque.peekLast());
        assertEquals(2, deque.pollLast());
        assertEquals(3, deque.peekLast());
        assertEquals(3, deque.pollLast());
        assertEquals(4, deque.peekLast());
        assertEquals(4, deque.pollLast());
        assertTrue(deque.offerLast(1));
        assertTrue(deque.offerLast(2));
        assertTrue(deque.offerLast(3));
        assertTrue(deque.offerLast(4));
        assertIterableEquals(List.of(1, 2, 3, 4), deque);
        assertEquals(4, deque.pollLast());
        assertEquals(1, deque.pollFirst());
        assertEquals(2, deque.pollFirst());
        assertEquals(3, deque.pollLast());
        assertIterableEquals(List.of(), deque);
    }

    @Test
    @DisplayName("测试循环数组实现双向队列")
    public void arrayDeque1() {
        ArrayDeque1<Integer> deque = new ArrayDeque1<>(4);
        assertTrue(deque.offerFirst(1));
        assertTrue(deque.offerFirst(2));
        assertTrue(deque.offerFirst(3));
        assertTrue(deque.offerFirst(4));
        assertEquals(1, deque.peekLast());
        assertEquals(1, deque.pollLast());
        assertEquals(2, deque.peekLast());
        assertEquals(2, deque.pollLast());
        assertEquals(3, deque.peekLast());
        assertEquals(3, deque.pollLast());
        assertEquals(4, deque.peekLast());
        assertEquals(4, deque.pollLast());
        assertTrue(deque.offerLast(1));
        assertTrue(deque.offerLast(2));
        assertTrue(deque.offerLast(3));
        assertTrue(deque.offerLast(4));
        assertIterableEquals(List.of(1, 2, 3, 4), deque);
        assertEquals(4, deque.pollLast());
        assertEquals(1, deque.pollFirst());
        assertEquals(2, deque.pollFirst());
        assertEquals(3, deque.pollLast());
        assertIterableEquals(List.of(), deque);
    }

    @Test
    @DisplayName("测试优先级队列1")
    public void priorityQueue1() {
        PriorityQueue1<Priority> deque = new PriorityQueue1<>(4);
        assertTrue(deque.offer(new PriorityImpl(1)));
        assertTrue(deque.offer(()->{return 2;}));
        assertTrue(deque.offer(()->{return 3;}));
        assertTrue(deque.offer(()->{return 4;}));
        assertEquals(4, deque.peek().priority());
        assertEquals(4, deque.poll().priority());
        assertEquals(3, deque.peek().priority());
        assertEquals(3, deque.poll().priority());
        assertEquals(2, deque.peek().priority());
        assertEquals(2, deque.poll().priority());
        assertEquals(1, deque.peek().priority());
        assertEquals(1, deque.poll().priority());
        assertIterableEquals(List.of(), deque);
    }

    @Test
    @DisplayName("测试优先级队列2")
    public void priorityQueue2() {
        PriorityQueue2<Priority> deque = new PriorityQueue2<>(4);
        assertTrue(deque.offer(new PriorityImpl(1)));
        assertTrue(deque.offer(()->{return 2;}));
        assertTrue(deque.offer(()->{return 3;}));
        assertTrue(deque.offer(()->{return 0;}));
        assertEquals(3, deque.peek().priority());
        assertEquals(3, deque.poll().priority());
        assertEquals(2, deque.peek().priority());
        assertEquals(2, deque.poll().priority());
        assertEquals(1, deque.peek().priority());
        assertEquals(1, deque.poll().priority());
        assertEquals(0, deque.peek().priority());
        assertEquals(0, deque.poll().priority());
        assertIterableEquals(List.of(), deque);
    }

    @Test
    @DisplayName("测试优先级队列4")
    public void priorityQueue4() {
        PriorityQueue4<Priority> deque = new PriorityQueue4<>(4);
        assertTrue(deque.offer(new PriorityImpl(1)));
        assertTrue(deque.offer(()->{return 2;}));
        assertTrue(deque.offer(()->{return 3;}));
        assertTrue(deque.offer(()->{return 0;}));
        assertEquals(3, deque.peek().priority());
        assertEquals(3, deque.poll().priority());
        assertEquals(2, deque.peek().priority());
        assertEquals(2, deque.poll().priority());
        assertEquals(1, deque.peek().priority());
        assertEquals(1, deque.poll().priority());
        assertEquals(0, deque.peek().priority());
        assertEquals(0, deque.poll().priority());
        assertIterableEquals(List.of(), deque);
    }
}
