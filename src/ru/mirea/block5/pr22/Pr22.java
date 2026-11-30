package ru.mirea.block5.pr22;

import java.util.Scanner;

public class Pr22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите RPN-выражение через пробелы, например: 2 3 +");
        if (!sc.hasNextLine()) return;
        try {
            System.out.println("Результат: " + RpnCalculator.calculate(sc.nextLine()));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
