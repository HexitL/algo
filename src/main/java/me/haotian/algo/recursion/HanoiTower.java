package me.haotian.algo.recursion;

import java.util.LinkedList;

/**
 * HanoiTower
 *
 * @author lht
 * @since 2026/11/25
 */
public class HanoiTower {
    private static final LinkedList<Integer> a = new LinkedList<>();
    private static final LinkedList<Integer> b = new LinkedList<>();
    private static final LinkedList<Integer> c = new LinkedList<>();

    private static void init(int n) {
        for (int i = n; i > 0; i--) {
            a.addLast(i);
        }
    }

    /***
     * 模拟汉诺塔移动过程
     *
     * @param n 圆盘个数
     * @param a 原始柱子
     * @param b 借助柱子
     * @param c 目标柱子
     */
    public static void move(int n,
                            LinkedList<Integer> a,
                            LinkedList<Integer> b,
                            LinkedList<Integer> c) {
        if (n == 0) {
            return;
        }
        move(n - 1, a, c, b);//将n - 1个圆盘借助c由a移到b
        c.addLast(a.removeLast());//将最底下的圆盘从a移到c
        print();
        move(n - 1, b, a, c);//将n - 1个圆盘借助a由b移到c
    }

    static void main() {
        init(4);
        print();
        move(4, a, b, c);
    }

    private static void print() {
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
