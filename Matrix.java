public class Matrix {
    public static void main (String[] args) {
        double[][] matrix = {
            {1, 5, 3},
            {8, 4, 10},
            {7, 12, 6}
        };

        double max = matrix[0][0];
        int indexRow = 0;
        int indexCol = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (max < matrix[i][j]) {
                    max = matrix[i][j];
                    indexRow = i;
                    indexCol = j;
                }
            }
        }
        System.out.println("Max value in matrix: " + max);
        System.out.println("Tại vị trí: [" + indexRow + "][" + indexCol + "]");

        double min = matrix[0][0];
        int indexRow1 = 0;
        int indexCol1 = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (min > matrix[i][j]) {
                    min = matrix[i][j];
                    indexRow1 = i;
                    indexCol1 = j;
                }
            }
        }
        System.out.println("Min value in matrix: " + min);
        System.out.println("Tại vị trí: [" + indexRow1 + "][" + indexCol1 + "]");
    }
}