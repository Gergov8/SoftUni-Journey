package uprajneniq.Upr_01;

import java.util.Scanner;

public class Repainting_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Прочитаме входните данни
        int nylon = Integer.parseInt(scanner.nextLine());
        int paint = Integer.parseInt(scanner.nextLine());
        int diluent = Integer.parseInt(scanner.nextLine());
        int hours = Integer.parseInt(scanner.nextLine());

        //Пресмятаме нужните материяли
        double sumLilMats = nylon * 1.50 + paint * 14.50 + diluent * 5.00;

        //Пресмятаме резервните материали
        double sumMats = (paint * (10.00 / 100)) * 14.50 + 2 * 1.50 + 0.40;

        //Събираме нужните материали с резервните
        double mats = sumMats + sumLilMats;

        //Пресмятаме работата
        double work = ((30.00 / 100)* mats) * hours;

        //Събираме работата с общите материали
        System.out.println(mats + work);

    }
}
