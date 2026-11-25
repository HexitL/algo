package me.haotian.algo.recursion;

/**
 * ReversePrintString
 *
 * @author lht
 * @since 2026/11/23
 */
public class ReversePrintString {
    public static void f(String s, int i) {
        if (i == s.length()) {
            return;
        }
        f(s, i + 1);
        System.out.println(s.charAt(i));
    }
}
