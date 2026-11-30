package ru.mirea.block5.pr23;

import java.util.ArrayDeque;
import java.util.NoSuchElementException;
import java.util.Random;

public class Pr23Test {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("Нарушен контракт очереди");
    }

    private static void empty(Queue q) {
        check(q.isEmpty() && q.size() == 0);
        try {q.element(); throw new AssertionError();}
        catch (NoSuchElementException e) {check(q.isEmpty());}
        try {q.dequeue(); throw new AssertionError();}
        catch (NoSuchElementException e) {check(q.isEmpty());}
        try {q.enqueue(null); throw new AssertionError();}
        catch (NullPointerException e) {check(q.isEmpty());}
    }

    private static void test(Queue q) {
        q.clear();
        empty(q);
        for (int i = 0; i < 4; i++) q.enqueue(i);
        check(q.dequeue().equals(0));
        check(q.dequeue().equals(1));
        for (int i = 4; i < 30; i++) q.enqueue(i);
        for (int i = 2; i < 30; i++) check(q.dequeue().equals(i));
        empty(q);
        ArrayDeque<Integer> a = new ArrayDeque<>();
        Random r = new Random(23);
        for (int i = 0; i < 10000; i++) {
            int op = r.nextInt(20);
            if (op < 10 || a.isEmpty()) {
                int x = r.nextInt();
                q.enqueue(x);
                a.add(x);
            } else if (op < 17) check(q.dequeue().equals(a.remove()));
            else if (op < 19) check(q.element().equals(a.element()));
            else {q.clear(); a.clear();}
            check(q.size() == a.size() && q.isEmpty() == a.isEmpty());
            if (!a.isEmpty()) check(q.element().equals(a.element()));
        }
        while (!a.isEmpty()) check(q.dequeue().equals(a.remove()));
        empty(q);
        q.enqueue(1);
        q.clear();
        q.clear();
        empty(q);
        q.enqueue(2);
        check(q.dequeue().equals(2));
    }

    public static void main(String[] args) {
        test(new ArrayQueue());
        test(new LinkedQueue());
        final ArrayQueueADT q = new ArrayQueueADT();
        test(new Queue() {
            public void enqueue(Object x) {ArrayQueueADT.enqueue(q, x);}
            public Object element() {return ArrayQueueADT.element(q);}
            public Object dequeue() {return ArrayQueueADT.dequeue(q);}
            public int size() {return ArrayQueueADT.size(q);}
            public boolean isEmpty() {return ArrayQueueADT.isEmpty(q);}
            public void clear() {ArrayQueueADT.clear(q);}
        });
        test(new Queue() {
            public void enqueue(Object x) {ArrayQueueModule.enqueue(x);}
            public Object element() {return ArrayQueueModule.element();}
            public Object dequeue() {return ArrayQueueModule.dequeue();}
            public int size() {return ArrayQueueModule.size();}
            public boolean isEmpty() {return ArrayQueueModule.isEmpty();}
            public void clear() {ArrayQueueModule.clear();}
        });
        ArrayQueueADT a = new ArrayQueueADT();
        ArrayQueueADT b = new ArrayQueueADT();
        ArrayQueueADT.enqueue(a, 1);
        ArrayQueueADT.enqueue(b, 2);
        check(ArrayQueueADT.dequeue(a).equals(1));
        check(ArrayQueueADT.dequeue(b).equals(2));
        Queue x = new ArrayQueue();
        Queue y = new ArrayQueue();
        x.enqueue(1);
        y.enqueue(2);
        check(x.dequeue().equals(1) && y.dequeue().equals(2));
        System.out.println("Все 4 реализации: FIFO, кольцевой переход, расширение, ошибки и 10000 операций проверены");
    }
}
