package ru.mirea.block5.pr23;

public class ArrayQueue extends AbstractQueue {
    // 0 <= size <= a.length; 0 <= head < a.length
    // Элемент i хранится в a[(head + i) % a.length], свободные ячейки null
    private Object[] a = new Object[4];
    private int head;

    protected void enqueueImpl(Object x) {
        if (size == a.length) {
            Object[] b = new Object[a.length * 2];
            for (int i = 0; i < size; i++) b[i] = a[(head + i) % a.length];
            a = b;
            head = 0;
        }
        a[(head + size) % a.length] = x;
    }

    protected Object elementImpl() {return a[head];}

    protected Object dequeueImpl() {
        Object x = a[head];
        a[head] = null;
        head = (head + 1) % a.length;
        return x;
    }

    protected void clearImpl() {
        a = new Object[4];
        head = 0;
    }
}
