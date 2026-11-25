package me.haotian.algo.recursion;

/**
 * BinarySearch
 *
 * @author lht
 * @since 2026/11/23
 */
public class BinarySearch {
    public static int f(int[] nums, int left, int right, int target) {
        if (left > right) {
            return left;
        }
        int mid = (right - left) / 2 + left;
        if (target <= nums[mid]) {
            return f(nums, left, mid - 1, target);
        } else {
            return f(nums, mid + 1, right, target);
        }
    }

    public static int f2(int[] nums, int left, int right, int target) {
        if (left > right) {
            return -1;
        }
        int mid = (left + right) >>> 1;
        if (target < nums[mid]) {
            return f2(nums, left, mid - 1, target);
        } else if (target > nums[mid]) {
            return f2(nums, mid + 1, right, target);
        } else {
            return mid;
        }
    }
}
