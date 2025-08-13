package dop.Dop_01;

import java.util.Scanner;

public class HousePainting_07 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double x = Double.parseDouble(scanner.nextLine());
        double y = Double.parseDouble(scanner.nextLine());
        double h = Double.parseDouble(scanner.nextLine());

        double frontBackWall = 2 * (x * x) - 1.2 * 2;
        double leftRightWall = 2 * (x * y) - 2 * (1.5 * 1.5);
        double roofRectangles = 2 * (x * y);
        double roofTriangle = 2 * ((x * h) / 2);

        double wholeWalls = frontBackWall + leftRightWall;
        double wholeRoofs = roofRectangles + roofTriangle;

        double greenUsed = wholeWalls / 3.4;
        double redUsed = wholeRoofs / 4.3;

        System.out.printf("%.2f", greenUsed);
        System.out.printf("%n%.2f", redUsed);

    }
}
