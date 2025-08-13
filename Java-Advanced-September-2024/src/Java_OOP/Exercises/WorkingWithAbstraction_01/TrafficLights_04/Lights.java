package JAVA_OOP.EXERCISE.WorkingWithAbstraction_01.TrafficLights_04;

public enum Lights {
    RED,
    GREEN,
    YELLOW;

    public static void updateLight(Lights[] signals) {
        // red -> green -> yellow -> red
        for (int i = 0; i < signals.length; i++) {
            switch (signals[i]) {
                case RED -> signals[i] = Lights.GREEN;
                case GREEN -> signals[i] = Lights.YELLOW;
                case YELLOW -> signals[i] = Lights.RED;
            }
        }
    }

    public static void printLight(Lights[] signals){
        for (Lights signal : signals) {
            System.out.print(signal + " ");
        }
        System.out.println();
    }
}
