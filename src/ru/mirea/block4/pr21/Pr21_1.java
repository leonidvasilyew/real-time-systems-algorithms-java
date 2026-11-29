package ru.mirea.block4.pr21;

import java.util.ArrayList;

public class Pr21_1 {
    public static <T> ArrayList<T> toList(T[] array) {
        ArrayList<T> list = new ArrayList<>();
        for (T item : array) {
            list.add(item);
        }
        return list;
    }

    public static void main(String[] args) {
        String[] words = {"Java", "Python", "C++"};
        Integer[] numbers = {1, 2, 3};
        System.out.println(toList(words));
        System.out.println(toList(numbers));
    }
}
