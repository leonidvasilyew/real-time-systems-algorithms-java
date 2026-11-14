package ru.mirea.block3.pr9;

import ru.mirea.block2.pr10.Pr10_2_SortBySurname;
import ru.mirea.block2.pr9.Pr9_1_Student;
import ru.mirea.block2.pr9.Pr9_2_SortingStudentsByGPA;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Pr9_3_MergeStudents {
    public static ArrayList<Pr9_1_Student> mergeSort(ArrayList<Pr9_1_Student> a, Comparator<Pr9_1_Student> c) {
        if (a.size() < 2) {
            return a;
        }
        int m = a.size() / 2;
        ArrayList<Pr9_1_Student> l = new ArrayList<>();
        ArrayList<Pr9_1_Student> r = new ArrayList<>();
        for (int i = 0; i < a.size(); i++) {
            if (i < m) {
                l.add(a.get(i));
            } else {
                r.add(a.get(i));
            }
        }
        return merge(mergeSort(l, c), mergeSort(r, c), c);
    }

    public static ArrayList<Pr9_1_Student> merge(ArrayList<Pr9_1_Student> a, ArrayList<Pr9_1_Student> b, Comparator<Pr9_1_Student> c) {
        ArrayList<Pr9_1_Student> res = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < a.size() && j < b.size()) {
            if (c.compare(a.get(i), b.get(j)) <= 0) {
                res.add(a.get(i));
                i++;
            } else {
                res.add(b.get(j));
                j++;
            }
        }
        while (i < a.size()) {
            res.add(a.get(i));
            i++;
        }
        while (j < b.size()) {
            res.add(b.get(j));
            j++;
        }
        return res;
    }

    public static void print(String t, ArrayList<Pr9_1_Student> a) {
        System.out.println(t);
        for (Pr9_1_Student s : a) {
            System.out.println(s);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ArrayList<Pr9_1_Student> a = new ArrayList<>();
        a.add(new Pr9_1_Student(105, "Иван", "Петров", "ИВТ", 2, "КВБО-11-25", 4.25));
        a.add(new Pr9_1_Student(101, "Анна", "Смирнова", "ИВТ", 2, "КВБО-11-25", 4.80));
        a.add(new Pr9_1_Student(107, "Денис", "Волков", "ИВТ", 2, "КВБО-11-25", 3.75));
        a.add(new Pr9_1_Student(114, "Фёдор", "Зайцев", "ИВТ", 2, "КВБО-11-25", 4.40));

        ArrayList<Pr9_1_Student> b = new ArrayList<>();
        b.add(new Pr9_1_Student(110, "Олег", "Кузнецов", "ПИ", 1, "КВБО-02-26", 3.90));
        b.add(new Pr9_1_Student(103, "Мария", "Орлова", "ПИ", 1, "КВБО-02-26", 4.55));
        b.add(new Pr9_1_Student(112, "Елена", "Белова", "ПИ", 1, "КВБО-02-26", 4.10));

        print("Первый список:", a);
        print("Второй список:", b);

        Scanner sc = new Scanner(System.in);
        System.out.println("1. По среднему баллу (по убыванию)");
        System.out.println("2. По фамилии");
        int k = 0;
        while (k != 1 && k != 2) {
            System.out.print("Как сортировать: ");
            if (!sc.hasNextLine()) {
                return;
            }
            String s = sc.nextLine().trim();
            if (s.equals("1") || s.equals("2")) {
                k = Integer.parseInt(s);
            } else {
                System.out.println("Введите 1 или 2");
            }
        }

        Comparator<Pr9_1_Student> c;
        if (k == 1) {
            c = new Pr9_2_SortingStudentsByGPA();
        } else {
            c = new Pr10_2_SortBySurname();
        }
        a = mergeSort(a, c);
        b = mergeSort(b, c);
        print("Первый список после сортировки слиянием:", a);
        print("Второй список после сортировки слиянием:", b);
        print("Общий отсортированный список:", merge(a, b, c));
    }
}
