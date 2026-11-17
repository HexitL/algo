package me.haotian.algo.search;

import me.haotian.algo.array.MyArrayList;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description: 二分查找
 * @Date: 2026-07-26-13:14
 */
public class BinarySearch {
    public static void main(String[] args) {
        MyArrayList<Integer> list = new MyArrayList<>();
        list.add(-1);
        System.out.println(list.get(2));
        System.out.println(list);
        System.out.println(list.size());
    }

    //二分查找基础版
    public static int binarySearchBasic(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = (left + right) >>> 1;
            if (target <= nums[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    //二分查找改动版
    public static int binarySearchAlternative(int[] nums, int target) {
        int left = 0;
        int right = nums.length;
        while (left < right) {
            int mid = (left + right) >>> 1;
            if (target <= nums[mid]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    //二分查找平衡版
    public static int binarySearchBalance(int[] nums, int target) {
        int left = 0;
        int right = nums.length;
        while (1 < right - left) {
            int mid = (right - left) / 2 + left;
            if (target < nums[mid]) {
                right = mid;
            } else {
                left = mid;
            }
        }
        if (nums[left] == target) {
            return left;
        } else {
            return -1;
        }
    }
}
