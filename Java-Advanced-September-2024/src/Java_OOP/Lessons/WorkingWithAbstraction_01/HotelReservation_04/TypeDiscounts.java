package JAVA_OOP.LESSONS.WorkingWithAbstraction_01.HotelReservation_04;

public enum TypeDiscounts {

    VIP(0.20),
    SecondVisit(0.10),
    None(0);

    private double discountSize;

    TypeDiscounts(double discountSize) {
        this.discountSize = discountSize;
    }

    public double getDiscountSize() {
        return discountSize;
    }
}
