package me.haotian.algo.search;

import me.haotian.algo.recursion.*;
import me.haotian.algo.recursion.BinarySearch;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TestRecursion
 *
 * @author lht
 * @since 2026/11/23
 */
public class TestRecursion {
    @Test
    @DisplayName("阶乘测试")
    public void factorial() {
        assertEquals(120, Factorial.f(5));
    }

    @Test
    @DisplayName("反向打印字符串测试")
    public void reversePrintString() {
        ReversePrintString.f("0123", 0);
    }

    @Test
    @DisplayName("二分查找测试")
    public void binarySearch() {
        int[] nums = {1, 2, 3, 3, 3, 4, 5};
        assertEquals(0, BinarySearch.f(nums, 0, nums.length - 1, 1));
        assertEquals(5, BinarySearch.f(nums, 0, nums.length - 1, 4));
        assertEquals(7, BinarySearch.f(nums, 0, nums.length - 1, 6));
        assertEquals(0, BinarySearch.f2(nums, 0, nums.length - 1, 1));
        assertEquals(5, BinarySearch.f2(nums, 0, nums.length - 1, 4));
        assertEquals(-1, BinarySearch.f2(nums, 0, nums.length - 1, 6));
    }

    @Test
    @DisplayName("冒泡排序测试")
    public void bubbleSort() {
        int[] nums = {5, 4, 3, 2, 1, 15, 14, 13, 12, 11, 25, 24, 23, 22, 21};
        BubbleSort.f(nums, nums.length - 1);
        System.out.println(Arrays.toString(nums));
    }

    @Test
    @DisplayName("插入排序测试")
    public void insertionSort() {
        int[] nums = {5, 4, 3, 2, 1};
        InsertionSort.f(nums, 1);
        System.out.println(Arrays.toString(nums));
    }

    @Test
    @DisplayName("斐波那契测试")
    public void fibonacci() {
        assertEquals(1, Fibonacci.fibonacci(1));
        assertEquals(1, Fibonacci.fibonacci(2));
        assertEquals(2, Fibonacci.fibonacci(3));
        assertEquals(3, Fibonacci.fibonacci(4));
        assertEquals(5, Fibonacci.fibonacci(5));
        assertEquals(8, Fibonacci.fibonacci(6));
    }
}
