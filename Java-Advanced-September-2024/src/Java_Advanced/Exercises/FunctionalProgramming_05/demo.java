package NORMAL_ADVANCED.EXERCISES.FunctionalProgramming_05;

import java.util.Scanner;
import java.util.function.*;

public class demo {
    public static void main(String[] args) {

        //
        //Function<InputParameter, ReturnType> -> use with apply
        //

        //Function<Integer, Integer> powerOf2Func = a -> a * a;
        Function<Integer, Integer> powerOf2Func = (a) -> {
            if (a % 2 == 0) {
                return a * a;
            }
            return  (a - 1) * a;
        };
        int result = powerOf2Func.apply(5);
        System.out.println(result);

        //
        //Consumer<InputParameter> -> use with accept
        //

        Consumer<Integer> printNumber = a -> System.out.println(a);
        //Consumer<Integer> printNumber = System.out::println;
        printNumber.accept(100);

        //
        //Supplier<ReturnType> -> use with get
        //

        Supplier<Scanner> getScannerSupplier = () -> new Scanner(System.in);
        Scanner scanner = getScannerSupplier.get();

        //
        //Predicate<InputParameter> -> return true / false -> use with test
        //

        Predicate<Integer> isEvenPredicate = a -> a % 2 == 0;
        System.out.println(isEvenPredicate.test(25));

        //
        //BiFunction<InputParameter1, InputParameter2, ReturnType> -> use with apply
        //

        BiFunction<Integer, Integer, Long> multiplyBiFunc = (a, b) -> (long) (a * b);
        System.out.println(multiplyBiFunc.apply(5, 6));

    }

    private static int powerOf2(int a) {
        return a * a;
    }

    private static void print (int a) {
        System.out.println(a);
    }

    private static Scanner getScanner () {
        return new Scanner(System.in);
    }

    private static boolean isEven (int a) {
        return a % 2 == 0;
    }

    private static int multiply (int a, int b) {
        return a * b;
    }
}
