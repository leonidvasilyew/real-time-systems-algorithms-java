package ru.mirea.block4.pr20;

class MinMax<T extends Comparable<T>> {
    private T[] values;

    public MinMax(T[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Массив пуст");
        }
        this.values = values;
    }

    public T min() {
        T result = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i].compareTo(result) < 0) result = values[i];
        }
        return result;
    }

    public T max() {
        T result = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i].compareTo(result) > 0) result = values[i];
        }
        return result;
    }
}

class Calculator {
    public static <T extends Number, V extends Number> double sum(T a, V b) { return a.doubleValue() + b.doubleValue(); }
    public static <T extends Number, V extends Number> double subtraction(T a, V b) { return a.doubleValue() - b.doubleValue(); }
    public static <T extends Number, V extends Number> double multiply(T a, V b) { return a.doubleValue() * b.doubleValue(); }
    public static <T extends Number, V extends Number> double divide(T a, V b) {
        if (b.doubleValue() == 0) throw new ArithmeticException("Деление на ноль");
        return a.doubleValue() / b.doubleValue();
    }
}

public class Pr20_4 {
    public static void main(String[] args) {
        Integer[] numbers = {5, 2, 8, 1};
        MinMax<Integer> m = new MinMax<>(numbers);
        System.out.println("Минимум: " + m.min());
        System.out.println("Максимум: " + m.max());
        System.out.println("Сумма: " + Calculator.sum(5, 2.5));
        System.out.println("Разность: " + Calculator.subtraction(5, 2.5));
        System.out.println("Произведение: " + Calculator.multiply(5, 2.5));
        System.out.println("Частное: " + Calculator.divide(5, 2.5));
    }
}
