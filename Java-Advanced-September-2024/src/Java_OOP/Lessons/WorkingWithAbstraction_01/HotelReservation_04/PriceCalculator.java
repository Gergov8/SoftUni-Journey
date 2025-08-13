package JAVA_OOP.LESSONS.WorkingWithAbstraction_01.HotelReservation_04;

public class PriceCalculator {
    public static double calculatePrice(double pricePerDay, int numberOfDays, Seasons seasons, TypeDiscounts discounts) {

        double basePrice = pricePerDay * numberOfDays * seasons.getMultiplyPriceBy();

        return basePrice - (basePrice * discounts.getDiscountSize());
    }
}
