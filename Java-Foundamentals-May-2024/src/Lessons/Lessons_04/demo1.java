package Lessons.Lessons_04;

public class demo1 {
    public static void main(String[] args) {


        printNumbersFromOneToThree();

        printNumbersFromFiftyTo100();

        printNumbersFromOneToThree();

        printNumbersFromFiftyTo100();
    }

    public static void printNumbersFromOneToThree () {
        System.out.println(1);
        System.out.println(2);
        System.out.println(3);
    }
    public static void printNumbersFromFiftyTo100 () {
        for (int i = 50; i <= 100; i++) {
            System.out.println(i);
        }
    }
}
