package ru.mirea.block4.pr18;

public class pr18_5 {
    public void getDetails(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
            System.out.println("Ключ: " + key);
        } catch (NullPointerException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        pr18_5 obj = new pr18_5();
        obj.getDetails(null);
        obj.getDetails("abc");
    }
}
