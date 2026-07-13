package Array.TwoDArray;

import java.util.Arrays;

public class SetMatrixZeroBetter {
    public static void main(String[] args){
        int[][] mat = {
                {1,1,1,1},
                {1,0,0,1},
                {1,1,0,1},
                {1,1,1,1}
        };
        setZeroes(mat);
        PrintTwoDArray(mat);
    }
    public static void setZeroes(int[][] matrix){
        int[] ZeroRow = new int[matrix.length];
        int[] ZeroColumn = new int[matrix[0].length];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if(matrix[i][j] == 0){
                    ZeroRow[i] = 1;
                    ZeroColumn[j] = 1;
                }
            }
        }
        //set row
        for (int i = 0; i < ZeroRow.length; i++) {
            if(ZeroRow[i] == 1){
                for (int j = 0; j < matrix.length; j++) {
                    matrix[i][j] = 0;
                }
            }
        }
        //set column
        for (int i = 0; i < ZeroColumn.length; i++) {
            if(ZeroColumn[i] == 1){
                for (int j = 0; j < matrix.length; j++) {
                    matrix[j][i] = 0;
                }
            }
        }
    }
    public static void PrintTwoDArray(int[][] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + "      ");
            }
            System.out.println();
        }
    }

}
