package ru.mirea.block4.pr18;

import java.util.Scanner;

public class pr18_4 {
    public void exceptionDemo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        String s = sc.next();

        try {
            int i = Integer.parseInt(s);
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: нужно ввести целое число");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: делить на ноль нельзя");
        } finally {
            System.out.println("Блок finally выполнен");
        }
    }

    public static void main(String[] args) {
        pr18_4 obj = new pr18_4();
        obj.exceptionDemo();
    }
}
