package org.hw5;

import org.cw_6_exeptions_matrix.matrix.WorkWithMatrix;

public class MainMatrixHW {
    public static void main(String[] args) {
      WorkWithMatrixHW matrixHW = new WorkWithMatrixHW();

//      int [] [] testMatrix = matrixHW.createMatrix(-7,8,6); //тестовая матрица

//     int [] [] testMatrix2 = new int [] []{
//             {111, 1, 11, 33333},
//             {2, 22, 222, 33}
//         };
 //matrixHW.printMatrix(testMatrix);

        //Point 1.1
      int [] [] firstMatrix = new int[][] {
        {1,1,1},
        {1,1,1},
        {1,1,1}
};
      matrixHW.printMatrix(firstMatrix);

      // Point 1.2
matrixHW.fillingOfLeftDiagonal(firstMatrix,8,true);

//    Point 1.3
        int [][] lineMatrix = matrixHW.createMatrix(0,4,5);

//        Point 1.4
        int [] [] twoFourMatrix = matrixHW.createMatrix(2,4,9);
        matrixHW.fillingOfLeftDiagonal(twoFourMatrix,8,true);

        // Point 1.5
        int [] [] fourFourMatrix = matrixHW.createMatrix(4,4,2);
        matrixHW.fillingOfRightDiagonal(fourFourMatrix,9);

//        Point 1.6
        int [] [] threeThreeMatrix = matrixHW.createMatrix(3,3,4);
        matrixHW.fillingBothDiagonal(threeThreeMatrix,7,false);

    }

}
