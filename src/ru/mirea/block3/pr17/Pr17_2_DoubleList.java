package ru.mirea.block3.pr17;

public class Pr17_2_DoubleList extends Pr17_0_Group {
    private Pr17_2_Node begin;
    private Pr17_2_Node end;

    public Pr17_2_DoubleList() {
        super("Двусвязный список");
        begin = null;
        end = null;
    }

    @Override
    public void add(Pr17_0_Student s) {
        Pr17_2_Node e = new Pr17_2_Node(s);
        if (begin == null) {
            begin = e;
        } else {
            e.prev = end;
            end.next = e;
        }
        end = e;
        n++;
    }

    private Pr17_2_Node node(int i) {
        Pr17_2_Node p;
        if (i < n / 2) {
            p = begin;
            for (int k = 0; k < i; k++) {
                p = p.next;
            }
        } else {
            p = end;
            for (int k = n - 1; k > i; k--) {
                p = p.prev;
            }
        }
        return p;
    }

    @Override
    public Pr17_0_Student get(int i) {
        if (i < 0 || i >= n) {
            return null;
        }
        return node(i).data;
    }

    @Override
    public Pr17_0_Student remove(int i) {
        if (i < 0 || i >= n) {
            return null;
        }
        Pr17_2_Node p = node(i);
        if (p.prev == null) {
            begin = p.next;
        } else {
            p.prev.next = p.next;
        }
        if (p.next == null) {
            end = p.prev;
        } else {
            p.next.prev = p.prev;
        }
        n--;
        return p.data;
    }

    @Override
    public void clear() {
        begin = null;
        end = null;
        n = 0;
    }

    @Override
    public void print() {
        if (begin == null) {
            System.out.println("Список пуст");
            return;
        }
        Pr17_2_Node p = begin;
        int k = 1;
        while (p != null) {
            System.out.print(k + ". ");
            p.data.print();
            p = p.next;
            k++;
        }
    }

    public void printBack() {
        if (end == null) {
            System.out.println("Список пуст");
            return;
        }
        Pr17_2_Node p = end;
        int k = n;
        while (p != null) {
            System.out.print(k + ". ");
            p.data.print();
            p = p.prev;
            k--;
        }
    }
}
