package ru.mirea.block3.pr17;

import java.util.Scanner;

public class Pr17_0_Input {
    public static String readLine(Scanner sc, String t) {
        System.out.print(t);
        if (!sc.hasNextLine()) {
            System.out.println("\nВвод закончился");
            System.exit(0);
        }
        return sc.nextLine().trim();
    }

    public static int readInt(Scanner sc, String t, int a, int b) {
        while (true) {
            String s = readLine(sc, t);
            if (s.matches("-?\\d{1,9}")) {
                int x = Integer.parseInt(s);
                if (x >= a && x <= b) {
                    return x;
                }
            }
            System.out.println("Нужно целое число от " + a + " до " + b);
        }
    }

    public static String readText(Scanner sc, String t, String re, String err) {
        while (true) {
            String s = readLine(sc, t);
            if (s.matches(re)) {
                return s;
            }
            System.out.println(err);
        }
    }
}
