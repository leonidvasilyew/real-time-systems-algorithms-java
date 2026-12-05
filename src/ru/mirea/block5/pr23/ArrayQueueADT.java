package ru.mirea.block5.pr23;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;

public class ArrayQueueADT {

    // 0 <= size <= a.length; элемент i: a[(head + i) % a.length]
    private final Object[] a = new Object[10];
    private int head;
    private int size;

    // Пред: x != null и q.size < q.a.length; пост: x в конце, размер увеличен на 1
    public static void enqueue(ArrayQueueADT q, Object x) {
        Objects.requireNonNull(x, "Элемент не должен быть null");
        if (q.size == q.a.length) throw new IllegalStateException("Переполнение очереди");
        q.a[(q.head + q.size) % q.a.length] = x;
        q.size++;
    }

    // Пред: size > 0; пост: первый элемент возвращён без удаления
    public static Object element(ArrayQueueADT q) {
        if (q.size == 0) throw new NoSuchElementException("Очередь пуста");
        return q.a[q.head];
    }

    // Пред: size > 0; пост: первый элемент удалён, size уменьшен на 1
    public static Object dequeue(ArrayQueueADT q) {
        Object x = element(q);
        q.a[q.head] = null;
        q.head = (q.head + 1) % q.a.length;
        q.size--;
        return x;
    }

    // Пост: число элементов; очередь не изменена
    public static int size(ArrayQueueADT q) {return q.size;}
    // Пост: size == 0; очередь не изменена
    public static boolean isEmpty(ArrayQueueADT q) {return q.size == 0;}

    // Пост: size == 0, все элементы удалены
    public static void clear(ArrayQueueADT q) {
        Arrays.fill(q.a, null);
        q.head = 0;
        q.size = 0;
    }
}
