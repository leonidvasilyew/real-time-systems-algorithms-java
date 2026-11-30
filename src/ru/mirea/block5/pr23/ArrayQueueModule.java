package ru.mirea.block5.pr23;

import java.util.NoSuchElementException;
import java.util.Objects;

public class ArrayQueueModule {
    private ArrayQueueModule() {}

    // 0 <= size <= a.length; элемент i: a[(head + i) % a.length]
    private static Object[] a = new Object[4];
    private static int head;
    private static int size;

    // Пред: x != null; пост: x в конце, size увеличен на 1
    public static void enqueue(Object x) {
        Objects.requireNonNull(x, "Элемент не должен быть null");
        if (size == a.length) {
            Object[] b = new Object[a.length * 2];
            for (int i = 0; i < size; i++) b[i] = a[(head + i) % a.length];
            a = b;
            head = 0;
        }
        a[(head + size) % a.length] = x;
        size++;
    }

    // Пред: size > 0; пост: первый элемент возвращён без удаления
    public static Object element() {
        if (size == 0) throw new NoSuchElementException("Очередь пуста");
        return a[head];
    }

    // Пред: size > 0; пост: первый элемент удалён, size уменьшен на 1
    public static Object dequeue() {
        Object x = element();
        a[head] = null;
        head = (head + 1) % a.length;
        size--;
        return x;
    }

    // Пост: число элементов; очередь не изменена
    public static int size() {return size;}
    // Пост: size == 0; очередь не изменена
    public static boolean isEmpty() {return size == 0;}

    // Пост: size == 0, все элементы удалены
    public static void clear() {
        a = new Object[4];
        head = 0;
        size = 0;
    }
}
