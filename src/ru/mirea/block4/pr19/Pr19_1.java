package ru.mirea.block4.pr19;

import java.util.Scanner;

class InvalidInnException extends Exception {
    public InvalidInnException(String message) {
        super(message);
    }
}

public class Pr19_1 {
    public static void checkInn(String inn) throws InvalidInnException {
        if (inn.length() != 12) {
            throw new InvalidInnException("ИНН должен состоять из 12 цифр");
        }
        int[] d = new int[12];
        for (int i = 0; i < d.length; i++) {
            if (inn.charAt(i) < '0' || inn.charAt(i) > '9') {
                throw new InvalidInnException("ИНН должен содержать только цифры");
            }
            d[i] = inn.charAt(i) - '0';
        }
        int n11 = (7 * d[0] + 2 * d[1] + 4 * d[2] + 10 * d[3] + 3 * d[4]
                + 5 * d[5] + 9 * d[6] + 4 * d[7] + 6 * d[8] + 8 * d[9]) % 11 % 10;
        int n12 = (3 * d[0] + 7 * d[1] + 2 * d[2] + 4 * d[3] + 10 * d[4]
                + 3 * d[5] + 5 * d[6] + 9 * d[7] + 4 * d[8] + 6 * d[9] + 8 * d[10]) % 11 % 10;
        if (n11 != d[10] || n12 != d[11]) {
            throw new InvalidInnException("Неверные контрольные цифры ИНН");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ФИО: ");
        String name = sc.nextLine();
        System.out.print("ИНН: ");
        String inn = sc.nextLine();
        try {
            if (name.trim().isEmpty()) {
                System.out.println("Введите ФИО");
                return;
            }
            checkInn(inn);
            System.out.println("Заказ оформлен: " + name);
        } catch (InvalidInnException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
