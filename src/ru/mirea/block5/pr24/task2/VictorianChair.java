package ru.mirea.block5.pr24.task2;

public class VictorianChair implements Chair {
    private final int age;
    public VictorianChair(int age) {
        if (age < 0) throw new IllegalArgumentException("Возраст не может быть отрицательным");
        this.age = age;
    }
    public int getAge() {return age;}
}
