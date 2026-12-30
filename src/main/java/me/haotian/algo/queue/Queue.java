package me.haotian.algo.queue;

public interface Queue<E> {
    /**
     * 插入元素到队列尾部
     *
     * @param value 元素值
     * @return 插入成功标识 true成功 false失败
     */
    boolean offer(E value);

    /**
     * 获取队列头部元素并移除
     *
     * @return 队列头部元素
     */
    E poll();

    /**
     * 获取队列头部元素
     *
     * @return 队列头部元素
     */
    E peek();

    /**
     * 检查队列是否为空
     *
     * @return 队列为空返回true 否则返回false
     */
    boolean isEmpty();

    /**
     * 检查队列是否已满
     *
     * @return 队列容量已满返回true 否则返回false
     */
    boolean isFull();
}
