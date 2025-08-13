package JAVA_OOP.EXERCISE.WorkingWithAbstraction_01.CardsWithPower_03;

public enum Suits {

    CLUBS(0),
    DIAMONDS(13),
    HEARTS(26),
    SPADES(39);

    private int suitPower;

    Suits(int suitPower) {
        this.suitPower = suitPower;
    }

    public int getSuitPower() {
        return this.suitPower;
    }
}
