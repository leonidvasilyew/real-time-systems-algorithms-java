package ru.mirea.block5.pr22;

public class Pr22Test {
    public static void main(String[] args) {
        show("2 3 +");
        show("2 3 * 4 5 * +");
        show("2 3 4 5 6 * + - /");
        show("1 2 + *");
        show("1 0 /");
    }

    private static void show(String expression) {
        try {
            double result = RpnCalculator.calculate(expression);
            System.out.println(expression + " = " + result);
        } catch (IllegalArgumentException e) {
            System.out.println(expression + " → Ошибка: " + e.getMessage());
        }
    }
}
