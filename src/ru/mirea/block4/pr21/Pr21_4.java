package ru.mirea.block4.pr21;

import java.io.File;
import java.util.ArrayList;

public class Pr21_4 {
    public static void printDirectory(String path) {
        File directory = new File(path);
        File[] files = directory.listFiles();
        if (files == null) {
            System.out.println("Не удалось прочитать каталог");
            return;
        }
        ArrayList<File> list = new ArrayList<>();
        for (File file : files) {
            list.add(file);
        }
        for (int i = 0; i < list.size() && i < 5; i++) {
            System.out.println(list.get(i).getName());
        }
    }

    public static void main(String[] args) {
        printDirectory(".");
    }
}
