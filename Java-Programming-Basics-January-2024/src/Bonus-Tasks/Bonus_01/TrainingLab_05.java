package dop.Dop_01;

import java.util.Scanner;

public class TrainingLab_05 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double h = Double.parseDouble(scanner.nextLine());
        double w = Double.parseDouble(scanner.nextLine());

        double workplaceWidht = 0.70;
        double workplaceLenght = 1.20;
        double corridor = 1.00;


        double deskonrow = w - corridor;
        double numbofdesk = Math.floor(deskonrow / workplaceWidht);

        double rowsinarea = Math.floor(h / workplaceLenght);

        double resulr = numbofdesk * rowsinarea - 3;
        System.out.printf("%.2f" , resulr);



    }

}