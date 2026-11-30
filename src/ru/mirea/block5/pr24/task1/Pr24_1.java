package ru.mirea.block5.pr24.task1;

public class Pr24_1 {
    public static void main(String[] args) {
        ComplexAbstractFactory f = new ConcreteFactory();
        System.out.println(f.createComplex());
        System.out.println(f.createComplex(3, -4));
    }
}
