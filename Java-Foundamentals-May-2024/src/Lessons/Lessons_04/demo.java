package Lessons.Lessons_04;

import java.util.Scanner;

public class demo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        /*System.out.println(1);
        System.out.println(2);
        System.out.println(3);*/

        printHeaderPart();

        //Средна част на касовата бележка -> Продукти (артикули) - цената за всеки артикул, общата сума
        int countBurgs = Integer.parseInt(scanner.nextLine());
        double totalPrice = 0;
        for (int i = 1; i <= countBurgs ; i++) {
            String burger = scanner.nextLine();
            double price = Double.parseDouble(scanner.nextLine());
            totalPrice += price;
            printMiddlePart(burger, price, totalPrice);
        }

        printFooterPart();


    }
    //Когато създаваме МЕТОД
    //1. {public/private} - access modifier (модификатори на достъп)

    //2. static - можем да си викаме методам директно с неговото име в класа, в който го създаваме

    //3. вид на метода - има 2 вида - void

    //4. името на метода - името трябва да бъде максимално говорящо (да отговаря на въпроса - Какво прави този метод?)

    //5. () - записваме параметри (args), с които ще работим

    //6 {} - мястото, където ще пишем кода, който искаме да се изпълни

    public static void printHeaderPart () {
        //Горна част на касова бележка -> издател(Име на фирмата), адрес
        System.out.println("Burgers OOD, Pazar Lovech");
    }

    public static void printFooterPart () {
        //Долна част на касовата бележка -> час и дата
        System.out.println("05-June-2024 15:24");
    }

    public static void printMiddlePart(String burger, double price, double totalPrice) {

        System.out.printf("%s: %.2flv", burger, price);


    }
}
