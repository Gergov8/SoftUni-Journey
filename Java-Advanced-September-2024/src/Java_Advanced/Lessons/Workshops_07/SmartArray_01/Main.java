package NORMAL_ADVANCED.LESSONS.Workshops_07.SmartArray_01;

public class Main {
    public static void main(String[] args) {


        // Празен SmartArray
        SmartArray smartArray = new SmartArray();

        // Добавям 2 исла
        smartArray.add(5); // индекс 1
        smartArray.add(7); // индекс 2

        System.out.println(smartArray.remove(1));

    }
}
