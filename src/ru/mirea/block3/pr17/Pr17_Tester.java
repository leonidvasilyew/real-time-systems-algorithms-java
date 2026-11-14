package ru.mirea.block3.pr17;

import java.util.Scanner;

public class Pr17_Tester {
    public static final String FILE = "group.txt";

    public static Pr17_0_Group create(Scanner sc) {
        System.out.println("1. Односвязный список");
        System.out.println("2. Двусвязный список");
        System.out.println("3. Кольцевой список");
        int k = Pr17_0_Input.readInt(sc, "Вид списка: ", 1, 3);
        if (k == 1) {
            return new Pr17_1_SingleList();
        } else if (k == 2) {
            return new Pr17_2_DoubleList();
        }
        return new Pr17_3_CircleList();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pr17_0_Group g = create(sc);

        while (true) {
            System.out.println("\n" + g.getTitle() + ", студентов: " + g.size());
            System.out.println("1. Добавить студента");
            System.out.println("2. Удалить студента");
            System.out.println("3. Показать студента");
            System.out.println("4. Показать всех");
            System.out.println("5. Очистить список");
            System.out.println("6. Проверить на пустоту");
            System.out.println("7. Записать в файл " + FILE);
            System.out.println("8. Прочитать из файла " + FILE);
            System.out.println("9. Создать новый пустой список");
            System.out.println("10. Показать с конца (двусвязный)");
            System.out.println("0. Выход");
            int k = Pr17_0_Input.readInt(sc, "Выберите действие: ", 0, 10);
            if (k == 0) {
                break;
            }

            switch (k) {
                case 1: {
                    Pr17_0_Student s = new Pr17_0_Student();
                    s.read(sc);
                    g.add(s);
                    System.out.println("Студент добавлен");
                    break;
                }
                case 2:
                case 3: {
                    if (g.isEmpty()) {
                        System.out.println("Список пуст");
                        break;
                    }
                    int i = Pr17_0_Input.readInt(sc, "Номер (1-" + g.size() + "): ", 1, g.size()) - 1;
                    if (k == 2) {
                        System.out.println("Удалён: " + g.remove(i));
                    } else {
                        g.print(i);
                    }
                    break;
                }
                case 4:
                    g.print();
                    break;
                case 5:
                    g.clear();
                    System.out.println("Список очищен");
                    break;
                case 6:
                    if (g.isEmpty()) {
                        System.out.println("Список пуст");
                    } else {
                        System.out.println("Список не пуст");
                    }
                    break;
                case 7:
                    if (g.save(FILE)) {
                        System.out.println("Записано студентов: " + g.size());
                    } else {
                        System.out.println("Не удалось записать файл");
                    }
                    break;
                case 8: {
                    int bad = g.load(FILE);
                    if (bad == -1) {
                        System.out.println("Файл " + FILE + " не найден");
                    } else {
                        System.out.println("Прочитано студентов: " + g.size() + ", пропущено строк с ошибкой: " + bad);
                    }
                    break;
                }
                case 9:
                    g = create(sc);
                    break;
                case 10:
                    if (g instanceof Pr17_2_DoubleList) {
                        ((Pr17_2_DoubleList) g).printBack();
                    } else {
                        System.out.println("С конца можно пройти только по двусвязному списку");
                    }
                    break;
            }
        }
        sc.close();
    }
}
