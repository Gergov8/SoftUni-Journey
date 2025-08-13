package uprajneniq.Upr_01;

import java.util.Scanner;

public class FishTank_09 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Прочитаме входните данни
        int lenght = Integer.parseInt(scanner.nextLine());
        int Latitude = Integer.parseInt(scanner.nextLine());
        int height = Integer.parseInt(scanner.nextLine());
        double percentSand = Double.parseDouble(scanner.nextLine());

        //Пресмятаме обема на аквариума
        double volume = (lenght * Latitude * height) * 0.001;

        //Пресмятаме общо вместимостта в аквариума
        double fishTankVolumeWithSand = volume - (volume * (percentSand / 100));

        System.out.println(fishTankVolumeWithSand);

    }
}
