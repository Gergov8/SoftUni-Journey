package JAVA_OOP.LESSONS.Inheritance_03.RandomArrayList_03;

import java.util.ArrayList;

public class RandomArrayList<T> extends ArrayList<T> {

    public T getRandomElement() {
        return super.removeFirst();
    }
}
