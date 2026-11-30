package ru.mirea.block5.pr24.task2;

public class Client {
    private Chair chair;
    public void setChair(Chair chair) {
        if (chair == null) throw new IllegalArgumentException("Стул не выбран");
        this.chair = chair;
    }
    public void sit() {
        if (chair == null) throw new IllegalStateException("Сначала выберите стул");
        System.out.println("Клиент сел на " + chair.getClass().getSimpleName());
    }
}
