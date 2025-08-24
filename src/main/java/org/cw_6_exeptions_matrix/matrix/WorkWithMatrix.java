package org.cw_6_exeptions_matrix.matrix;

public class WorkWithMatrix {
    public void printMatrix(int[][] matrixForPrinting) {
        System.out.println("-".repeat(20));
        for (int i = 0; i < matrixForPrinting.length; i++) {
            for (int j = 0; j < matrixForPrinting[i].length; j++) {
                System.out.print(matrixForPrinting[i][j] + " ");
            }
            System.out.println();
        }
    }

    public int [] [] createSquareMatrix(int size) {
        int [] [] tempMatrix = new int [size] [size];
        for (int i = 0; i < tempMatrix.length; i++) {
            for (int j = 0; j < tempMatrix[i].length; j++) {
                tempMatrix[i][j] = j + 1 + tempMatrix.length * i;
            }
        }
        printMatrix(tempMatrix);
        return tempMatrix;
    }

}

