package ru.mirea.block5.pr22;

public class Pr22Test {
    public static void main(String[] args) {
        String[] s = {"2 3 +", "2 3 * 4 5 * +", "2 3 4 5 6 * + - /", "8 3 -", "8 2 /", "-2 1.5 *", "  2   3 +  ", "5"};
        double[] expected = {5, 26, -2.0 / 31, 5, 4, -3, 5, 5};
        for (int i = 0; i < s.length; i++) {
            double actual = RpnCalculator.calculate(s[i]);
            if (Math.abs(actual - expected[i]) > 1e-10) throw new AssertionError(s[i]);
            System.out.println(s[i] + " = " + actual);
        }
        String[] bad = {null, "", " ", "+", "1 +", "1 2 + *", "1 2", "1 0 /", "1 -0.0 /", "q", "NaN", "Infinity", "1e309", "1e308 1e308 *"};
        for (String t : bad) {
            try {
                RpnCalculator.calculate(t);
                throw new AssertionError("Нет ошибки: " + t);
            } catch (IllegalArgumentException e) {
                System.out.println(t + ": " + e.getMessage());
            }
        }
        System.out.println("Проверки калькулятора пройдены");
    }
}
