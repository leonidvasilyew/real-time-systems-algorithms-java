package ru.mirea.block3.pr17;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public abstract class Pr17_0_Group {
    protected int n;
    private String title;

    public Pr17_0_Group(String title) {
        this.title = title;
        n = 0;
    }

    public abstract void add(Pr17_0_Student s);
    public abstract Pr17_0_Student get(int i);
    public abstract Pr17_0_Student remove(int i);
    public abstract void clear();
    public abstract void print();

    public String getTitle() {return title;}
    public int size() {return n;}

    public boolean isEmpty() {
        return n == 0;
    }

    public void print(int i) {
        Pr17_0_Student s = get(i);
        if (s == null) {
            System.out.println("Нет студента с таким номером");
        } else {
            System.out.print((i + 1) + ". ");
            s.print();
        }
    }

    public boolean save(String f) {
        try {
            PrintWriter w = new PrintWriter(f);
            for (int i = 0; i < n; i++) {
                w.println(get(i).toLine());
            }
            w.close();
            return true;
        } catch (FileNotFoundException e) {
            return false;
        }
    }

    public int load(String f) {
        Scanner in;
        try {
            in = new Scanner(new File(f));
        } catch (FileNotFoundException e) {
            return -1;
        }
        clear();
        int bad = 0;
        while (in.hasNextLine()) {
            Pr17_0_Student s = Pr17_0_Student.fromLine(in.nextLine());
            if (s == null) {
                bad++;
            } else {
                add(s);
            }
        }
        in.close();
        return bad;
    }
}
