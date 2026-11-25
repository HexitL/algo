package me.haotian.algo.recursion;

/**
 * BubbleSort
 *
 * @author lht
 * @since 2026/11/23
 */
public class BubbleSort {
    public static void f(int[] nums, int j) {
        if (j == 0) {
            return;
        }
        int x = 0;
        for (int i = 0; i < j; i++) {
            if (nums[i] > nums[i + 1]) {
                int temp = nums[i];
                nums[i] = nums[i + 1];
                nums[i + 1] = temp;
                x = i;
            }
        }
        f(nums, x);
    }
}
