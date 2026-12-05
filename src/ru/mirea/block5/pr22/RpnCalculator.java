package ru.mirea.block5.pr22;

import java.util.Stack;

public class RpnCalculator {
    public static double calculate(String s) {
        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException("Введите выражение");
        }
        Stack<Double> stack = new Stack<>();
        for (String t : s.trim().split("\\s+")) {
            if (t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/")) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Недостаточно чисел для операции " + t);
                }
                double b = stack.pop();
                double a = stack.pop();
                double c;
                switch (t) {
                    case "+": c = a + b; break;
                    case "-": c = a - b; break;
                    case "*": c = a * b; break;
                    default: // деление
                        if (b == 0) throw new IllegalArgumentException("Деление на ноль");
                        c = a / b;
                }
                if (!Double.isFinite(c)) throw new IllegalArgumentException("Переполнение");
                stack.push(c);
            } else {
                try {
                    double a = Double.parseDouble(t);
                    if (!Double.isFinite(a)) throw new NumberFormatException();
                    stack.push(a);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Неверное число: " + t);
                }
            }
        }
        if (stack.size() != 1) throw new IllegalArgumentException("В выражении остались лишние числа");
        return stack.pop();
    }
}
