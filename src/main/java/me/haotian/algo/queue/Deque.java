package me.haotian.algo.queue;

public interface Deque<E> {
    /**
     * 添加元素至队列头部
     *
     * @param value 元素
     * @return 添加成功返回true 否则返回false
     */
    boolean offerFirst(E value);

    /**
     * 添加元素至队列尾部
     *
     * @param value 元素
     * @return 添加成功返回true 否则返回false
     */
    boolean offerLast(E value);

    /**
     * 移除队列头部元素并返回
     *
     * @return 元素
     */
    E pollFirst();

    /**
     * 移除队列尾部元素并返回
     *
     * @return 元素
     */
    E pollLast();

    /**
     * 获取队列头部元素并返回
     *
     * @return 元素
     */
    E peekFirst();

    /**
     * 获取队列尾部元素并返回
     *
     * @return 元素
     */
    E peekLast();

    /**
     * 判断队列是否已满
     *
     * @return 队列已满返回true 否则返回false
     */
    boolean isFull();

    /**
     * 判断队列是否为空
     *
     * @return 队列为空返回true 否则返回false
     */
    boolean isEmpty();
}
