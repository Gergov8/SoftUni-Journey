package Lessons.Lessons_07_AssociativeArrays;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class demo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //                                ВИДОВЕ АСОЦИАТИВНИ МАСИВИ
        // 1. HashMap - Подредбата на записите НЯМА ЗНАЧЕНИЕ -> записите се подреждат на случаен принцип
        // 2. LinkedHashMap - Подредбата зависи от реда на добавяне
        // 3. TreeMap - Записите се сортират спрямо ключа
        // !! Ключът в MAP-овете винаги е уникален -> елементите в него НИКОГА не могат да се повтарят !!

        Map<String, Double> students = new HashMap<>();

        // name.put() -> добавя елемент в MAP-а (винаги ключ и стойност респективно)
        students.put("Dimitar", 5.50);
        students.put("Martin", 5.58);
        students.put("Magdalena", 3.80);
        students.put("Georgi", 4.20);


        // Map-овете имат размер -> показва колко елемента има нашият MAP
        System.out.println(students.size());

        // !! Ключът в MAP-овете винаги е уникален -> елементите в него НИКОГА не могат да се повтарят !!
        students.put("Daniele", 2.58);
        students.put("Daniele", 2.58);
        // !! А ако ключът е еднакъв, но стойността е различна, тя просто се пренаписва с по - късно написаната !!
        students.put("Daniele", 3.20);

        //name.remove(key) -> премахва елемента само по ключ
        students.remove("Daniele");

        //name.containsKey() -> проверява дали даден елемент се съдържа в мапа, като отговаря с TRUE или FALSE
        students.containsKey("Georgi"); // ще върне TRUE
        students.containsKey("Roshko"); // ще вурне FALSE

        //name.containsValue() -> проверява дали дадена стойност се съдържа в мапа, като отговаря с TRUE или FALSE
        students.containsValue(5.50); // ще върне TRUE
        students.containsValue(9.50); // ще върне FALSE

        //name.clear() -> премахваме всички елементи
        students.clear();

        // Взимането на дадена стойност -> name.get(key)
        students.get("Martin");

        // добавяме запис само ако не съществува -> name.putIfAbsent(key, Value)
        students.putIfAbsent("Nino", 4.04);

    }
}
