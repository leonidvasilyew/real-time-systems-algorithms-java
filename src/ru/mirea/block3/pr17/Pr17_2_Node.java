package ru.mirea.block3.pr17;

public class Pr17_2_Node {
    Pr17_0_Student data;
    Pr17_2_Node prev;
    Pr17_2_Node next;

    public Pr17_2_Node(Pr17_0_Student data) {
        this.data = data;
        prev = null;
        next = null;
    }
}
