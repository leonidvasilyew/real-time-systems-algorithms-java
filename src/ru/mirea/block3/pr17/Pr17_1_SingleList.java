package ru.mirea.block3.pr17;

public class Pr17_1_SingleList extends Pr17_0_Group {
    private Pr17_1_Node head;

    public Pr17_1_SingleList() {
        super("Односвязный список");
        head = null;
    }

    @Override
    public void add(Pr17_0_Student s) {
        Pr17_1_Node e = new Pr17_1_Node(s);
        if (head == null) {
            head = e;
        } else {
            Pr17_1_Node p = head;
            while (p.next != null) {
                p = p.next;
            }
            p.next = e;
        }
        n++;
    }

    @Override
    public Pr17_0_Student get(int i) {
        if (i < 0 || i >= n) {
            return null;
        }
        Pr17_1_Node p = head;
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
        Pr17_0_Student s;
        if (i == 0) {
            s = head.data;
            head = head.next;
        } else {
            Pr17_1_Node p = head;
            for (int k = 0; k < i - 1; k++) {
                p = p.next;
            }
            s = p.next.data;
            p.next = p.next.next;
        }
        n--;
        return s;
    }

    @Override
    public void clear() {
        head = null;
        n = 0;
    }

    @Override
    public void print() {
        if (head == null) {
            System.out.println("Список пуст");
            return;
        }
        Pr17_1_Node p = head;
        int k = 1;
        while (p != null) {
            System.out.print(k + ". ");
            p.data.print();
            p = p.next;
            k++;
        }
    }
}
