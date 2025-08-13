package NORMAL_ADVANCED.LESSONS.SetsAndDictionaries_03;

import java.util.*;

public class demo {
    public static void main(String[] args) {

        Set<Integer> hashSet = new HashSet<>();

        hashSet.add(8);
        hashSet.add(5);
        hashSet.add(67);
        hashSet.add(13);
        hashSet.add(25);

        Set<Integer> treeSet = new TreeSet<>();

        treeSet.add(10);
        treeSet.add(1);
        treeSet.add(77);
        treeSet.add(60);
        treeSet.add(-20);

        Set<Integer> linkedHashSet = new LinkedHashSet<>();

        linkedHashSet.add(10);
        linkedHashSet.add(1);
        linkedHashSet.add(77);
        linkedHashSet.add(60);
        linkedHashSet.add(-20);

        Map<Integer, String> users = new HashMap<>();

        users.put(5, "Ivan");
        users.put(5, "Vik");
    }
}
