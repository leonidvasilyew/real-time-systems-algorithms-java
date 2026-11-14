package ru.mirea.block3.pr17;

import java.util.Scanner;

public class Pr17_0_Student {
    public static final String NAME = "[А-Яа-яЁёA-Za-z-]+";
    public static final String GROUP = "[А-Яа-яЁё]{4}-\\d{2}-\\d{2}";

    private String surname;
    private String name;
    private int age;
    private String group;

    public Pr17_0_Student() {
    }

    public Pr17_0_Student(String surname, String name, int age, String group) {
        this.surname = surname;
        this.name = name;
        this.age = age;
        this.group = group;
    }

    public String getSurname() {return surname;}
    public String getName() {return name;}
    public int getAge() {return age;}
    public String getGroup() {return group;}

    public void read(Scanner sc) {
        surname = Pr17_0_Input.readText(sc, "Фамилия: ", NAME, "Только буквы");
        name = Pr17_0_Input.readText(sc, "Имя: ", NAME, "Только буквы");
        age = Pr17_0_Input.readInt(sc, "Возраст: ", 14, 100);
        group = Pr17_0_Input.readText(sc, "Группа (КВБО-11-25): ", GROUP, "Группа пишется так: КВБО-11-25").toUpperCase();
    }

    public void print() {
        System.out.println(this);
    }

    public String toLine() {
        return surname + ";" + name + ";" + age + ";" + group;
    }

    public static Pr17_0_Student fromLine(String s) {
        String[] a = s.split(";");
        if (a.length != 4 || !a[0].matches(NAME) || !a[1].matches(NAME) || !a[3].matches(GROUP)) {
            return null;
        }
        if (!a[2].matches("\\d{1,3}")) {
            return null;
        }
        int age = Integer.parseInt(a[2]);
        if (age < 14 || age > 100) {
            return null;
        }
        return new Pr17_0_Student(a[0], a[1], age, a[3].toUpperCase());
    }

    @Override
    public String toString() {
        return String.format("%-12s %-10s %3d  %s", surname, name, age, group);
    }
}
