package ru.mirea.block5.pr23;

public class Pr23Test {
    private static void check(String operation, Object expected, Object actual) {
        System.out.println(operation + " — ожидали " + expected + ", получили " + actual);
        if (!expected.equals(actual)) throw new AssertionError(operation);
    }

    private static void testModule() {
        System.out.println("ArrayQueueModule");
        ArrayQueueModule.clear();
        for (int i = 1; i <= 10; i++) {
            ArrayQueueModule.enqueue(i);
        }
        check("Размер после добавления чисел от 1 до 10", 10, ArrayQueueModule.size());
        try {
            ArrayQueueModule.enqueue(11);
            throw new AssertionError("Ожидалось переполнение очереди");
        } catch (IllegalStateException e) {
            System.out.println("Добавляем 11 — " + e.getMessage());
        }
        check("Размер после ошибки", 10, ArrayQueueModule.size());
        check("Освобождаем место", 1, ArrayQueueModule.dequeue());
        ArrayQueueModule.enqueue(11);
        System.out.println("Снова добавляем 11");
        for (int i = 2; i <= 11; i++) {
            check("Забираем первый элемент", i, ArrayQueueModule.dequeue());
        }
        check("Очередь пуста", true, ArrayQueueModule.isEmpty());
    }

    private static void testADT() {
        System.out.println("ArrayQueueADT");
        ArrayQueueADT q1 = new ArrayQueueADT();
        ArrayQueueADT q2 = new ArrayQueueADT();
        ArrayQueueADT.enqueue(q1, 10);
        ArrayQueueADT.enqueue(q2, 20);
        check("Забираем из q1", 10, ArrayQueueADT.dequeue(q1));
        check("Забираем из q2", 20, ArrayQueueADT.dequeue(q2));
        for (int i = 1; i <= 10; i++) {
            ArrayQueueADT.enqueue(q1, i);
        }
        try {
            ArrayQueueADT.enqueue(q1, 11);
            throw new AssertionError("Ожидалось переполнение очереди");
        } catch (IllegalStateException e) {
            System.out.println("Добавляем 11 в q1 — " + e.getMessage());
        }
        check("Размер q1 после ошибки", 10, ArrayQueueADT.size(q1));
        check("Освобождаем место в q1", 1, ArrayQueueADT.dequeue(q1));
        ArrayQueueADT.enqueue(q1, 11);
        check("Размер q1 после добавления 11", 10, ArrayQueueADT.size(q1));
        check("Очередь q2 пуста", true, ArrayQueueADT.isEmpty(q2));
    }

    private static void testArrayCapacity() {
        ArrayQueue q = new ArrayQueue();
        for (int i = 1; i <= 10; i++) {
            q.enqueue(i);
        }
        try {
            q.enqueue(11);
            throw new AssertionError("Ожидалось переполнение очереди");
        } catch (IllegalStateException e) {
            System.out.println("Добавляем 11 — " + e.getMessage());
        }
        check("Размер после ошибки", 10, q.size());
        check("Освобождаем место", 1, q.dequeue());
        q.enqueue(11);
        check("Размер после добавления 11", 10, q.size());
    }

    private static void testQueue(String name, Queue q) {
        System.out.println(name);
        q.enqueue(10);
        q.enqueue(20);
        check("Смотрим первый элемент", 10, q.element());
        check("Забираем первый элемент", 10, q.dequeue());
        check("Забираем следующий элемент", 20, q.dequeue());
        check("Очередь пуста", true, q.isEmpty());
    }

    public static void main(String[] args) {
        testModule();
        System.out.println();
        testADT();
        System.out.println();
        testQueue("ArrayQueue", new ArrayQueue());
        testArrayCapacity();
        System.out.println();
        testQueue("LinkedQueue", new LinkedQueue());
    }
}
