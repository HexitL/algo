package me.haotian.algo.queue;

/**
 * PriorityImpl
 *
 * @author lht
 * @since 2026/12/11
 */
public class PriorityImpl implements Priority{
    private final int priority;

    public PriorityImpl(int priority) {
        this.priority = priority;
    }

    @Override
    public int priority() {
        return priority;
    }
}
