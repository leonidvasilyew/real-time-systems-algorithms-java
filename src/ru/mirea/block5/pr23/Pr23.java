package ru.mirea.block5.pr23;

public class Pr23 {
    public static void main(String[] args) {
        Queue[] queues = {new ArrayQueue(), new LinkedQueue()};
        for (Queue q : queues) {
            System.out.println(q.getClass().getSimpleName());
            for (int i = 1; i <= 5; i++) q.enqueue(i);
            System.out.println("Первый: " + q.element() + ", размер: " + q.size());
            while (!q.isEmpty()) System.out.print(q.dequeue() + " ");
            System.out.println();
            q.enqueue(10);
            q.clear();
            System.out.println("Пуста после clear: " + q.isEmpty());
        }
    }
}
