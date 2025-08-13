public class demo {
    public static void main(String[] args) {
        int a = 0;
        int b = 0;
        for (int i = 0; i <= 99; i++) {
            if (i % 2 != 0) {
                a += i;
                b++;
            }

        }
        System.out.println(a);
        System.out.println(b);
    }
}
