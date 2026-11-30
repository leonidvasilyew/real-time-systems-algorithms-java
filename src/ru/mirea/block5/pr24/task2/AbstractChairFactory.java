package ru.mirea.block5.pr24.task2;

public interface AbstractChairFactory {
    VictorianChair createVictorianChair();
    MagicChair createMagicianChair();
    FunctionalChair createFunctionalChair();
}
