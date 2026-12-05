package ru.mirea.block6.pr27;

import java.util.TreeSet;

public class Pr27_4 {
    public static void main(String[] args) {
        TreeSet<Integer> queue = new TreeSet<>();
        int[] priorities = {7, 2, 10, 4, 9, 1, 5, 8, 3, 6};
        for (int priority : priorities) {
            queue.add(priority);
        }
        for (int i = 0; i < 3; i++) {
            System.out.println(queue.pollFirst());
        }
    }
}
