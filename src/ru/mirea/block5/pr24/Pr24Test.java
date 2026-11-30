package ru.mirea.block5.pr24;

import ru.mirea.block5.pr24.task1.*;
import ru.mirea.block5.pr24.task2.*;

public class Pr24Test {
    public static void main(String[] args) {
        ComplexAbstractFactory f = new ConcreteFactory();
        Complex a = f.createComplex();
        Complex b = f.createComplex(-3, 4);
        if (a.getReal() != 0 || a.getImage() != 0 || b.getReal() != -3 || b.getImage() != 4 || a == f.createComplex()) throw new AssertionError();
        AbstractChairFactory cf = new ChairFactory();
        if (cf.createVictorianChair().getAge() != 100 || cf.createFunctionalChair().sum(-2, 3) != 1) throw new AssertionError();
        Client c = new Client();
        try {c.sit(); throw new AssertionError();}
        catch (IllegalStateException e) {System.out.println(e.getMessage());}
        try {c.setChair(null); throw new AssertionError();}
        catch (IllegalArgumentException e) {System.out.println(e.getMessage());}
        try {new VictorianChair(-1); throw new AssertionError();}
        catch (IllegalArgumentException e) {System.out.println(e.getMessage());}
        Chair[] chairs = {cf.createVictorianChair(), cf.createMagicianChair(), cf.createFunctionalChair()};
        for (Chair chair : chairs) {c.setChair(chair); c.sit();}
        System.out.println("Проверки фабрик пройдены");
    }
}
