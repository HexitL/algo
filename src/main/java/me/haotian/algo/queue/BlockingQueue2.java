package me.haotian.algo.queue;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * BlockingQueue2
 *
 * @author lht
 * @since 2026/12/30
 */
@SuppressWarnings("all")
public class BlockingQueue2<E> implements BlockingQueue<E> {
    private E[] array;
    private int head;
    private int tail;
    private AtomicInteger size;
    private ReentrantLock headlock = new ReentrantLock();
    private Condition headWaits = headlock.newCondition();
    private ReentrantLock taillock = new ReentrantLock();
    private Condition tailWaits = taillock.newCondition();

    public BlockingQueue2(int capacity) {
        this.array = (E[]) new Object[capacity];
    }

    @Override
    public void offer(E value) throws InterruptedException {
        taillock.lockInterruptibly();
        int c;
        try {
            while (isFull()) {
                tailWaits.await();
            }
            array[tail] = value;
            if (++tail == array.length) {
                tail = 0;
            }
            c = size.getAndIncrement();
            if (c < array.length - 1) {
                tailWaits.signal();
            }
        } finally {
            taillock.unlock();
        }
        if (c == 0) {
            headlock.lock();
            try {
                headWaits.signal();
            } finally {
                headlock.unlock();
            }
        }
    }

    @Override
    public boolean offer(E value, long timeOut) throws InterruptedException {
        return false;
    }

    @Override
    public E poll() throws InterruptedException {
        headlock.lockInterruptibly();
        E cur;
        int c;
        try {
            while (isEmpty()) {
                headWaits.await();
            }
            cur = array[head];
            array[head] = null;
            if (++head == array.length) {
                head = 0;
            }
            c = size.getAndDecrement();
            if (c > 1) {
                headWaits.signal();
            }
        } finally {
            headlock.unlock();
        }
        if (c == array.length) {
            taillock.lock();
            try {
                tailWaits.signal();
            } finally {
                taillock.unlock();
            }
        }
        return cur;
    }

    private boolean isFull() {
        return size.get() == array.length;
    }

    private boolean isEmpty() {
        return size.get() == 0;
    }
}
