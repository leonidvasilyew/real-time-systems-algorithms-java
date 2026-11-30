package ru.mirea.block5.pr23;

import java.util.NoSuchElementException;
import java.util.Objects;

public abstract class AbstractQueue implements Queue {
    protected int size;

    public void enqueue(Object x) {
        Objects.requireNonNull(x, "Элемент не должен быть null");
        enqueueImpl(x);
        size++;
    }

    public Object element() {
        checkEmpty();
        return elementImpl();
    }

    public Object dequeue() {
        checkEmpty();
        Object x = dequeueImpl();
        size--;
        return x;
    }

    public int size() {return size;}
    public boolean isEmpty() {return size == 0;}

    public void clear() {
        clearImpl();
        size = 0;
    }

    private void checkEmpty() {
        if (isEmpty()) throw new NoSuchElementException("Очередь пуста");
    }

    protected abstract void enqueueImpl(Object x);
    protected abstract Object elementImpl();
    protected abstract Object dequeueImpl();
    protected abstract void clearImpl();
}
