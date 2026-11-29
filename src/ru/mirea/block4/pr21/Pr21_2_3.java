package ru.mirea.block4.pr21;

class ArrayBox<T> {
    private T[] array;

    public ArrayBox(T[] array) {
        this.array = array;
    }

    public T get(int index) {
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException("Неверный индекс: " + index);
        }
        return array[index];
    }
}

public class Pr21_2_3 {
    public static void main(String[] args) {
        Integer[] numbers = {10, 20, 30};
        String[] words = {"Java", "Python"};
        ArrayBox<Integer> a = new ArrayBox<>(numbers);
        ArrayBox<String> b = new ArrayBox<>(words);
        System.out.println(a.get(1));
        System.out.println(b.get(0));
    }
}
