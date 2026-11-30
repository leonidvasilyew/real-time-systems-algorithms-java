package ru.mirea.block5.pr24.task2;

public class Pr24_2 {
    public static void main(String[] args) {
        AbstractChairFactory f = new ChairFactory();
        Client c = new Client();
        VictorianChair v = f.createVictorianChair();
        c.setChair(v);
        c.sit();
        System.out.println("Возраст: " + v.getAge());
        MagicChair m = f.createMagicianChair();
        c.setChair(m);
        c.sit();
        m.doMagic();
        FunctionalChair s = f.createFunctionalChair();
        c.setChair(s);
        c.sit();
        System.out.println("Сумма: " + s.sum(2, 3));
    }
}
