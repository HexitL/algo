package me.haotian.algo.search;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static me.haotian.algo.search.BinarySearch.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description: 二分查找测试
 * @Date: 2026-07-26-13:15
 */
public class TestBinarySearch {
    private static final int[] nums = {7, 13, 21, 30, 38, 44, 52, 53};

    //二分查找基础版测试
    @Test
    @DisplayName("binarySearchBasic 找到")
    public void test1() {
        assertEquals(0, binarySearchBasic(nums, 7));
        assertEquals(1, binarySearchBasic(nums, 13));
        assertEquals(2, binarySearchBasic(nums, 21));
        assertEquals(3, binarySearchBasic(nums, 30));
        assertEquals(4, binarySearchBasic(nums, 38));
        assertEquals(5, binarySearchBasic(nums, 44));
        assertEquals(6, binarySearchBasic(nums, 52));
        assertEquals(7, binarySearchBasic(nums, 53));
    }

    @Test
    @DisplayName("binarySearchBasic 未找到")
    public void test2() {
        assertEquals(1, binarySearchBasic(nums, 8));
        assertEquals(4, binarySearchBasic(nums, 35));
        assertEquals(8, binarySearchBasic(nums, 55));
    }

    //二分查找改动版测试
    @Test
    @DisplayName("binarySearchAlternative 找到")
    public void test3() {
        assertEquals(0, binarySearchAlternative(nums, 7));
        assertEquals(1, binarySearchAlternative(nums, 13));
        assertEquals(2, binarySearchAlternative(nums, 21));
        assertEquals(3, binarySearchAlternative(nums, 30));
        assertEquals(4, binarySearchAlternative(nums, 38));
        assertEquals(5, binarySearchAlternative(nums, 44));
        assertEquals(6, binarySearchAlternative(nums, 52));
        assertEquals(7, binarySearchAlternative(nums, 53));
    }

    @Test
    @DisplayName("binarySearchAlternative 未找到")
    public void test4() {
        assertEquals(1, binarySearchAlternative(nums, 8));
        assertEquals(4, binarySearchAlternative(nums, 35));
        assertEquals(8, binarySearchAlternative(nums, 55));
    }

    //二分查找改动版测试
    @Test
    @DisplayName("binarySearchBalance 找到")
    public void test5() {
        assertEquals(0, binarySearchBalance(nums, 7));
        assertEquals(1, binarySearchBalance(nums, 13));
        assertEquals(2, binarySearchBalance(nums, 21));
        assertEquals(3, binarySearchBalance(nums, 30));
        assertEquals(4, binarySearchBalance(nums, 38));
        assertEquals(5, binarySearchBalance(nums, 44));
        assertEquals(6, binarySearchBalance(nums, 52));
        assertEquals(7, binarySearchBalance(nums, 53));
    }

    @Test
    @DisplayName("binarySearchBalance 未找到")
    public void test6() {
        assertEquals(-1, binarySearchBalance(nums, 8));
        assertEquals(-1, binarySearchBalance(nums, 35));
        assertEquals(-1, binarySearchBalance(nums, 55));
    }
}
