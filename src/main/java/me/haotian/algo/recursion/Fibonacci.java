package me.haotian.algo.recursion;

import me.haotian.algo.array.MyArrayList;

import java.util.Arrays;

/**
 * Fibonacci
 *
 * @author lht
 * @since 2026/11/24
 */
public class Fibonacci {
    private static final MyArrayList<Integer> list = new MyArrayList<>();

    public static int fibonacci(int n) {
        int[] cache = new int[n + 1];
        Arrays.fill(cache, -1);
        cache[0] = 0;
        cache[1] = 1;
        return f(n, cache);
    }

    private static int f(int n, int[] cache) {
        if (cache[n] != -1) {
            return cache[n];
        }
        int result = f(n - 2, cache) + f(n - 1, cache);
        cache[n] = result;
        return cache[n];
    }
}
