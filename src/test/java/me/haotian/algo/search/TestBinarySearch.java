package me.haotian.algo.search;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static me.haotian.algo.search.BinarySearch.binarySearchBasic;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description: 二分查找测试
 * @Date: 2026-07-26-13:15
 */
public class TestBinarySearch {

    //二分查找基础版测试
    @Test
    @DisplayName("binarySearchBasic 找到")
    public void test1() {
        int[] nums = {7, 13, 21, 30, 38, 44, 52, 53};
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

    }
}
