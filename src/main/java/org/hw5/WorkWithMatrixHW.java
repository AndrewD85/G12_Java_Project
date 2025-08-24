package org.hw5;

public class WorkWithMatrixHW {

    public void printMatrix(int[][] myMatrix) {
int maxOfDigits = findMaxDigits(myMatrix);
        for (int i = 0; i < myMatrix.length; i++) {
            for (int j = 0; j < myMatrix[i].length; j++) {
                if (countDigits(myMatrix[i][j]) < maxOfDigits) {
                    System.out.print(" ".repeat(maxOfDigits-countDigits(myMatrix[i][j])) +
                            myMatrix[i][j] + " ");
                } else System.out.print(myMatrix[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("*".repeat(30));
    }

    public int checkSize (int size) {
        if (size == 0) {
            size = 1;
            System.out.println("Сторона не може бути 0");
        } else if (size < 0) {
            size = Math.abs(size);
            System.out.println("Сторона не може бути від'ємною");
        }
            return size;
    }

    public int[][] createMatrix(int size1, int size2, int value) {
      int sizeNew1 = checkSize(size1);
      int sizeNew2 = checkSize(size2);

      int[][] myMatrix = new int[sizeNew1][sizeNew2];
        for (int i = 0; i < sizeNew1; i++) {
            for (int j = 0; j < sizeNew2; j++) {
                myMatrix[i][j] = value;
            }
        }
        printMatrix(myMatrix);
        return myMatrix;
    }

    public boolean checkSquareMatrix (int [] [] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            if (matrix.length != matrix[i].length) {
                System.out.println("Матриця не квадратна");
                return false;
            }
        }
            return true;
        }

    public int[][] fillingOfLeftDiagonal(int[][] matrix, int value,boolean flag) {
if (checkSquareMatrix(matrix)) {
    for (int i = 0; i < matrix.length; i++) {
                matrix[i][i] = value;
            }
        }
        if (flag) {
        printMatrix(matrix);
        }
        return matrix;
    }


    public int[][] fillingOfRightDiagonal(int[][] matrix, int value) {
        if (checkSquareMatrix(matrix)) {
            int j = matrix.length - 1;
            for (int i = 0; i < matrix.length; i++) {
                matrix[i][j] = value;
                j = j - 1;
            }
            printMatrix(matrix);
        }
        return matrix;
    }

    public int [] [] fillingBothDiagonal (int [] [] bothMatrix, int value, boolean flag) {
        fillingOfLeftDiagonal(bothMatrix,value, flag);
        fillingOfRightDiagonal(bothMatrix,value);
        return bothMatrix;
    }

    public int countDigits(int number) {
        return String.valueOf(number).length();
    }

    public int  findMaxDigits (int [] [] matrix) {
        int digits = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (countDigits(matrix[i][j]) > digits) {
                    digits = countDigits(matrix[i][j]);
                }
            }
        }
        return digits;
    }
}

