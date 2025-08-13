package Lessons.Lessons_05;

import java.util.*;

public class ListOfProducts_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int numberOfProducts = Integer.parseInt(scanner.nextLine());;

        /*  4
         Potatoes  -3
         Tomatoes  -4
         Onions    -2
         Apples    -1 (AZBUCHEN RED)
         */

        List<String> products = new ArrayList<>();

        for (int i = 1; i <= numberOfProducts; i++) {

            String currentNum = scanner.nextLine();

            products.add(currentNum);
        }

        Collections.sort(products);  //podrezhda produktite v narastvasht red

        int ranking = 0;
        for (String prod:products) {
            ranking++;
            System.out.println(ranking + "." + prod);
        }

    }
}
