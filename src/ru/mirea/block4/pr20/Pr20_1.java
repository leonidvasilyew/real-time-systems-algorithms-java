package ru.mirea.block4.pr20;

class ThreeValues<T, V, K> {
    private T first;
    private V second;
    private K third;

    public ThreeValues(T first, V second, K third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public T getFirst() { return first; }
    public V getSecond() { return second; }
    public K getThird() { return third; }

    public void printTypes() {
        System.out.println(first.getClass().getSimpleName());
        System.out.println(second.getClass().getSimpleName());
        System.out.println(third.getClass().getSimpleName());
    }
}

public class Pr20_1 {
    public static void main(String[] args) {
        ThreeValues<String, Integer, Double> values = new ThreeValues<>("Java", 3, 2.5);
        System.out.println(values.getFirst());
        System.out.println(values.getSecond());
        System.out.println(values.getThird());
        values.printTypes();
    }
}
