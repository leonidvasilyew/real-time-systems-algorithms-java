package ru.mirea.block6.pr28;

import java.util.HashSet;
import java.util.TreeSet;

public class Pr28_1 {
    public static void main(String[] args) {
        HashSet<String> words = new HashSet<>();
        words.add("geeks");
        words.add("practice");
        words.add("contribute");
        words.add("ide");

        TreeSet<String> sortedWords = new TreeSet<>(words);
        System.out.println("HashSet: " + words);
        System.out.println("TreeSet: " + sortedWords);
    }
}
