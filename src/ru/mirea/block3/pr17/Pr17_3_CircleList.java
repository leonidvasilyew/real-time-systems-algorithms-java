package ru.mirea.block3.pr17;

public class Pr17_3_CircleList extends Pr17_0_Group {
    private Pr17_1_Node last;

    public Pr17_3_CircleList() {
        super("Кольцевой список");
        last = null;
    }

    @Override
    public void add(Pr17_0_Student s) {
        Pr17_1_Node e = new Pr17_1_Node(s);
        if (last == null) {
            e.next = e;
        } else {
            e.next = last.next;
            last.next = e;
        }
        last = e;
        n++;
    }

    @Override
    public Pr17_0_Student get(int i) {
        if (i < 0 || i >= n) {
            return null;
        }
        Pr17_1_Node p = last.next;
        for (int k = 0; k < i; k++) {
            p = p.next;
        }
        return p.data;
    }

    @Override
    public Pr17_0_Student remove(int i) {
        if (i < 0 || i >= n) {
            return null;
        }
        Pr17_1_Node q = last;
        for (int k = 0; k < i; k++) {
            q = q.next;
        }
        Pr17_1_Node d = q.next;
        if (n == 1) {
            last = null;
        } else {
            q.next = d.next;
            if (d == last) {
                last = q;
            }
        }
        n--;
        return d.data;
    }

    @Override
    public void clear() {
        last = null;
        n = 0;
    }

    @Override
    public void print() {
        if (last == null) {
            System.out.println("Список пуст");
            return;
        }
        Pr17_1_Node p = last.next;
        int k = 1;
        do {
            System.out.print(k + ". ");
            p.data.print();
            p = p.next;
            k++;
        } while (p != last.next);
    }
}
