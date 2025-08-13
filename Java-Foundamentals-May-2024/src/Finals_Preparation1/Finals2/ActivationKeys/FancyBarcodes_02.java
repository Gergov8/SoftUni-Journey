package Finals_Preparation1.Finals2.ActivationKeys;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FancyBarcodes_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int countRegex = Integer.parseInt(scanner.nextLine());

        String regex = "(?<surrounding>[@][#]+)(?<code>[A-Z][^_^\\W]{4,}[A-Z])(?<otherSurroundings>[@][#]+)";

        for (int i = 1; i <= countRegex; i++) {

            String input = scanner.nextLine();

            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(input);

            if (matcher.find()){
                String code = matcher.group("code");

                String group = "";
                for (int j = 0; j <= code.length() - 1; j++) {
                    char symbolAtCode = code.charAt(j);

                    if (Character.isDigit(symbolAtCode)) {
                        group += symbolAtCode;
                    }
                }
                if (group.equals("")) {
                    System.out.println("Product group: 00");
                } else {
                    System.out.printf("Product group: %s%n", group);
                }
            } else {
                System.out.println("Invalid barcode");
            }
        }
    }
}
