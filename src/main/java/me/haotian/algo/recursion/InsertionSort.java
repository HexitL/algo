package me.haotian.algo.recursion;

/**
 * InsertionSort
 *
 * @author lht
 * @since 2026/11/23
 */
public class InsertionSort {
    public static void f(int[] nums, int low) {
        if (low == nums.length) {
            return;
        }
        int j = nums[low];
        int i = low - 1;
        while (i >= 0 && nums[i] > j) {
            nums[i + 1] = nums[i--];
        }
        if (i + 1 != low) {
            nums[i + 1] = j;
        }
        f(nums, low + 1);
    }
}
