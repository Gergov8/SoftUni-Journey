package JAVA_OOP.LESSONS.WorkingWithAbstraction_01.HotelReservation_04;

public enum Seasons {

    Autumn(1),
    Spring(2),
    Winter(3),
    Summer(4);

    private int multiplyPriceBy;

    Seasons(int multiplyPriceBy) {
        this.multiplyPriceBy = multiplyPriceBy;
    }

    public int getMultiplyPriceBy() {
        return multiplyPriceBy;
    }
}
