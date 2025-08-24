package org.matrix;

public class MainClassMatrix {
    public static void main(String[] args) {
        WorkWithMatrix workWithMatrix = new WorkWithMatrix();
        int[][] matrix = workWithMatrix.createMatrix(3, 3, 8);
        workWithMatrix.fillLeftDiagonal(matrix, 1);
        System.out.println("-----");
        workWithMatrix.fillBothDiagonals(matrix, 2);

        // list

        // ArrayList<Integer> list = new ArrayList<>();
        // list.add(1);
        // list.add(2);
        // list.add(33);
        // list.add(4);
    }
}
