package ru.mirea.block5.pr23;

public interface Queue {
    // FIFO; элементы не null; size >= 0
    // Пред: x != null; пост при успехе: x добавлен в конец, size увеличен на 1
    // Если очередь заполнена, IllegalStateException и очередь не изменяется
    void enqueue(Object x);
    // Пред: size > 0; пост: первый элемент возвращён, очередь не изменена
    Object element();
    // Пред: size > 0; пост: первый элемент удалён и возвращён, size уменьшен на 1
    Object dequeue();
    // Пост: число элементов; очередь не изменена
    int size();
    // Пост: size == 0; очередь не изменена
    boolean isEmpty();
    // Пост: size == 0, все элементы удалены
    void clear();
}
