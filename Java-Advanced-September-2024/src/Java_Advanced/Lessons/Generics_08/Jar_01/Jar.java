package NORMAL_ADVANCED.LESSONS.Generics_08.Jar_01;

import java.util.ArrayDeque;

//Generic parameter - очаква да бъде заменен с някакъв тип данни
public class Jar<Т> {

    //При създаване на обект от този клас, полетата се инициализират със стойност null
    private ArrayDeque<Т> elements;

    public Jar() {
        this.elements = new ArrayDeque<>();
    }

    public void add(Т element) {
        this.elements.push(element);
    }

    public Т remove () {
        return this.elements.pop();
    }
}
