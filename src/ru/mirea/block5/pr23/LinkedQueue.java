package ru.mirea.block5.pr23;

public class LinkedQueue extends AbstractQueue {
    // size узлов; при size == 0 head == tail == null, иначе tail.next == null
    private Node head;
    private Node tail;

    private static class Node {
        Object value;
        Node next;
        Node(Object value) {this.value = value;}
    }

    protected void enqueueImpl(Object x) {
        Node n = new Node(x);
        if (size == 0) head = n;
        else tail.next = n;
        tail = n;
    }

    protected Object elementImpl() {return head.value;}

    protected Object dequeueImpl() {
        Object x = head.value;
        head = head.next;
        if (size == 1) tail = null;
        return x;
    }

    protected void clearImpl() {
        head = null;
        tail = null;
    }
}
