package ru.mirea.block5.pr23;

import java.util.Arrays;

public class ArrayQueue extends AbstractQueue {
    // 0 <= size <= a.length; 0 <= head < a.length
    // Элемент i хранится в a[(head + i) % a.length], свободные ячейки null
    private final Object[] a = new Object[10];
    private int head;

    protected void enqueueImpl(Object x) {
        if (size == a.length) throw new IllegalStateException("Переполнение очереди");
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
        Arrays.fill(a, null);
        head = 0;
    }
}
