package ru.mirea.block5.pr24.task2;

public class ChairFactory implements AbstractChairFactory {
    public VictorianChair createVictorianChair() {return new VictorianChair(100);}
    public MagicChair createMagicianChair() {return new MagicChair();}
    public FunctionalChair createFunctionalChair() {return new FunctionalChair();}
}
