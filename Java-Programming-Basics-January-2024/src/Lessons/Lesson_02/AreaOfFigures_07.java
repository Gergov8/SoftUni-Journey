package uroci.urok_02;

import java.util.Scanner;

public class AreaOfFigures_07 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double area = 0;
        String figure = scanner.nextLine();
        if(figure.equals("square")) {
            double side = Double.parseDouble(scanner.nextLine());
            area = side * side;
        } else if(figure.equals("rectangle")) {
            double a = Double.parseDouble(scanner.nextLine());
            double b = Double.parseDouble(scanner.nextLine());
            area = a * b;
        } else if(figure.equals("circle")) {
            double radius = Double.parseDouble(scanner.nextLine());
            area = (radius * radius) * Math.PI;
        } else if(figure.equals("triangle")) {
            double a2 = Double.parseDouble(scanner.nextLine());
            double h  = Double.parseDouble(scanner.nextLine());
            area = (a2 * h) / 2;
        }
        System.out.printf("%.3f", area);
    }
}
