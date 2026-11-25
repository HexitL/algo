package me.haotian.algo.recursion;

import java.util.Arrays;

/**
 * PascalTriangle
 *
 * @author lht
 * @since 2026/11/25
 */
public class PascalTriangle {
    private static void print(int n) {
        for (int i = 0; i < n; i++) {
            printSpace(n, i);
            for (int j = 0; j <= i; j++) {
                System.out.printf("%-4d", element(i, j));
            }
            System.out.println();
        }
    }

    private static int element(int i, int j) {
        if (j == 0 || i == j) {
            return 1;
        }
        return element(i - 1, j - 1) + element(i - 1, j);
    }

    private static void memory1(int n) {
        int[][] cache = new int[n][];
        for (int i = 0; i < n; i++) {
            cache[i] = new int[i + 1];
            printSpace(n, i);
            for (int j = 0; j <= i; j++) {
                System.out.printf("%-4d", element1(cache, i, j));
            }
            System.out.println();
        }
    }

    private static int element1(int[][] cache, int i, int j) {
        if (cache[i][j] > 0) {
            return cache[i][j];
        }
        if (j == 0 || i == j) {
            cache[i][j] = 1;
            return cache[i][j];
        }
        cache[i][j] = element1(cache, i - 1, j - 1) + element1(cache, i - 1, j);
        return cache[i][j];
    }

    private static void memory2(int n) {
        int[] row = new int[n];
        for (int i = 0; i < n; i++) {
            printSpace(n, i);
            element2(row, i);
            for (int j = 0; j <= i; j++) {
                System.out.printf("%-4d", row[j]);
            }
            System.out.println();
        }
    }

    private static void element2(int[] row, int i) {
        if (i == 0) {
            row[0] = 1;
            return;
        }
        for (int j = i; j > 0; j--) {
            row[j] = row[j] + row[j - 1];
        }
    }

    private static void printSpace(int n, int i) {
        int nums = (n - 1 - i) * 2;
        for (int j = 0; j < nums; j++) {
            System.out.print(" ");
        }
    }

    static void main() {
        memory2(5);
    }
}
