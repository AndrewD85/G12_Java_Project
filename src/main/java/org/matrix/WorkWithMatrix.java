package org.matrix;

public class WorkWithMatrix {
    /**
     * Create matrix with given rows, columns and fill it with value
     *
     * @param rows    - number of rows
     * @param columns - number of columns
     * @param value   - value to fill
     * @return - created matrix
     */
    public int[][] createMatrix(int rows, int columns, int value) {
//        rows = checkSize(rows);
//        columns = checkSize(columns);
        int[][] matrix = new int[checkSize(rows)][checkSize(columns)];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = value;
            }
        }
        printMatrix(matrix);
        return matrix;
    }

    private int checkSize(int size) {
        if (size == 0) {
            System.out.println("Size must be greater than 0. Using default size 1.");
            return 1;
        } else if (size < 0) {
            System.out.println("Size cannot be negative. Using positive value .");
            // -5 -> 5 -> Math.abs(size)
            return size * (-1);
        }
        return size;
    }

    private void printMatrix(int[][] matrix) {
        System.out.println("Matrix: ");
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    /**
     * Fill left diagonal of matrix with given value
     *
     * @param matrix - matrix to fill
     * @param value  - value to fill
     */
    public int[][] fillLeftDiagonal(int[][] matrix, int value , boolean print) {
        if (matrixIsSquare(matrix)) {
            for (int i = 0; i < matrix.length; i++) {
                matrix[i][i] = value;
            }
        }
        if (print) {
            printMatrix(matrix);
        }

        return matrix;
    }

    public int[][] fillLeftDiagonal(int[][] matrix, int value ){
        fillLeftDiagonal(matrix, value, true);
        return matrix;
    }

    private boolean matrixIsSquare(int[][] matrix) {
        // 1 2 3
        // 4
        // 6 7 8

//        if (matrix.length == matrix[0].length) {
//            return true;
//        }
        if (matrix == null || matrix.length == 0) {
            System.out.println("Matrix is empty or null");
            return false;
        }
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i].length != matrix.length) {
                System.out.println("Matrix is not square");
                return false;
            }
        }

        return true;
    }

    /** Fill right diagonal of matrix with given value
     *
     * @param matrix - matrix to fill
     * @param value  - value to fill
     */
    public int[][] fillRightDiagonal(int[][] matrix, int value) {
        if (matrixIsSquare(matrix)) {
            for (int i = 0; i < matrix.length; i++) {
                matrix[i][matrix.length - 1 - i] = value;
            }
        }
        printMatrix(matrix);
        return matrix;
    }

    /**
     * Fill both diagonals of matrix with given value
     *
     * @param matrix - matrix to fill
     * @param value  - value to fill
     */
    public int[][] fillBothDiagonals(int[][] matrix, int value) {
//        fillLeftDiagonal(matrix, value);
        fillRightDiagonal(fillLeftDiagonal(matrix, value, false), value);
        return matrix;
    }

}
