package ru.mirea.block6.pr27;

public class Pr27_1_3 {
    public static void main(String[] args) {
        hashtab table = new hashtab();
        table.hashtabInit();

        String[] keys = {"Aa", "BB", "cat", "dog", "fox", "owl", "hare", "wolf", "bear", "elk"};
        for (int i = 0; i < keys.length; i++) {
            table.hashtabAdd(keys[i], "Значение " + (i + 1));
        }
        for (String key : keys) {
            System.out.println(key + " = " + table.hashtabLookup(key));
        }

        System.out.println("Поиск Aa: " + table.hashtabLookup("Aa"));
        System.out.println("Удаление Aa: " + table.hashtabDelete("Aa"));
        System.out.println("Поиск Aa после удаления: " + table.hashtabLookup("Aa"));
        System.out.println("Поиск BB: " + table.hashtabLookup("BB"));
    }
}
