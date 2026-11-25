package me.haotian.algo.recursion;

/**
 * Factorial
 *
 * @author lht
 * @since 2026/11/23
 */
public class Factorial {
    public static int f(int n) {
        if (n == 1) {
            return 1;
        }
        return n * f(n - 1);
    }
}
