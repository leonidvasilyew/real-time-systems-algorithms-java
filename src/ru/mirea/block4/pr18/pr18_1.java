package ru.mirea.block4.pr18;

public class pr18_1 {
    public void exceptionDemo() {
//        try {
            System.out.println(2 / 0);
//        } catch (ArithmeticException e) {
//            System.out.println(e);
//        }
    }

    public static void main(String[] args) {
        pr18_1 obj = new pr18_1();
        obj.exceptionDemo();
    }

}
