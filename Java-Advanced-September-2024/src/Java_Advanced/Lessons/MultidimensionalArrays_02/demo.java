package NORMAL_ADVANCED.LESSONS.MultidimensionalArrays_02;

public class demo {
    public static void main(String[] args) {

        int[] array = new int [5];
//        int[] array2 = {2, 3, 5, 6};
        array[0] = 2;
        array[1] = 4;
        array[2] = 7;
        array[3] = 8;
        array[4] = 1;

        // 1. Създавам матрица с 3 на брой реда и 4 колони за всеки ред
        int[][] matrix = new int[3][4];
//        int[][] matrix2 = {
//                {2, 3, 5, 6},
//                {2, 3, 5, 6},
//                {2, 3, 5, 6}
//        };

        // 2. Достъпвм клетка в матрица
        matrix[1][3] = 5;
        matrix[0][0] = 1;
        matrix[0][1] = 2;
        matrix[0][2] = 3;
        matrix[0][3] = 4;
        int number = matrix[1][3];

        // Достъпвам конкретен ред в матрицата
        matrix[1] = new int[]{8, 7, 6, 5};
        System.out.println(matrix[1].length);

        // 3. обхождане на матрица
        // array.length - броят клетки от този масив
        for (int i = 0; i <= array.length - 1; i++) {
            System.out.print(array[i] + " ");
        }

        // matrix.length - броят на редовете на моята матрица
        for (int row = 0; row <= matrix.length - 1 ; row++) {

            System.out.println();
            for (int col = 0; col <= matrix[row].length - 1; col++) {
                System.out.print(matrix[row][col] + " ");
            }

        }
    }
}
