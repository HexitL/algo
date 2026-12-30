package me.haotian.algo.queue;

public interface BlockingQueue<E> {
    /**
     * 添加元素
     *
     * @param value 待添加的元素
     */
    void offer(E value) throws InterruptedException;

    /**
     * 添加元素
     *
     * @param value   待添加的元素
     * @param timeOut 超时时间
     * @return 是否添加成功，成功返回true，失败则返回false
     */
    boolean offer(E value, long timeOut) throws InterruptedException;

    /**
     * 移除元素
     *
     * @return 被移除的元素
     */
    E poll() throws InterruptedException;
}
