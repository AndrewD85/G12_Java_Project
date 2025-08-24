package org.cw_6_exeptions_matrix.matrix;

import org.hw4.WorkWithMassive;

public class MainClassMatrix {

    //        1 2 3
//        4 5
//        7 8 9 10
//
//         Square matrix
//         3 1 1  00 01 02
//         1 3 1  10 11 12
//         1 1 3  20 21 22
//
//        Priamokuhtna matrix
//         1 2 3 4
//         5 6 7 8

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 5}, {7, 8, 9, 10}};

        System.out.println("Number of row = " + matrix.length);
        System.out.println("Number of elements in 2 row (index 1) = " + matrix[1].length);
        System.out.println("Element [2][1] = " + matrix[2][1]);
        // System.out.println(matrix);

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        WorkWithMatrix workWithMatrix = new WorkWithMatrix();
        workWithMatrix.printMatrix(matrix);

        workWithMatrix.createSquareMatrix(15);

    }
}
