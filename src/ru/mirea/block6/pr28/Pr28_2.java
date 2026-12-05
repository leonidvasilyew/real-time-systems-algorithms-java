package ru.mirea.block6.pr28;

import java.util.HashMap;
import java.util.Map;

public class Pr28_2 {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> people = new HashMap<>();
        people.put("Иванов", "Алексей");
        people.put("Петров", "Дмитрий");
        people.put("Сидоров", "Алексей");
        people.put("Смирнов", "Иван");
        people.put("Кузнецов", "Дмитрий");
        people.put("Попов", "Алексей");
        people.put("Волков", "Олег");
        people.put("Орлов", "Антон");
        people.put("Соколов", "Михаил");
        people.put("Лебедев", "Сергей");
        return people;
    }

    public static int getSameFirstNameCount(Map<String, String> people) {
        return countRepeated(people.values());
    }

    public static int getSameLastNameCount(Map<String, String> people) {
        return countRepeated(people.keySet());
    }

    private static int countRepeated(Iterable<String> names) {
        Map<String, Integer> counts = new HashMap<>();
        for (String name : names) {
            counts.put(name, counts.getOrDefault(name, 0) + 1);
        }

        int result = 0;
        for (int count : counts.values()) {
            if (count > 1) {
                result += count;
            }
        }
        return result;
    }
}
