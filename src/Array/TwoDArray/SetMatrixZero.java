package Array.TwoDArray;

public class SetMatrixZero {
    public static void main(String[] args) {
        int[][] mat = {
                {1,1,1,-1},
                {1,0,0,1},
                {1,1,0,1},
                {1,1,1,1}
        };
        setZeros(mat);
        PrintTwoDArray(mat);
    }
    public static void PrintTwoDArray(int[][] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + "      ");
            }
            System.out.println();
        }
    }
    public static void setZeros(int[][] matrix){
        int n = matrix.length;
        int m = matrix[0].length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(matrix[i][j] == 0){
                    //set row
                    for (int k = 0; k < m; k++) {
                        if(matrix[i][k] == 0) continue;
                        matrix[i][k] = -1;
                    }
                    //set column
                    for (int k = 0; k < n; k++) {
                        if(matrix[k][j] == 0) continue;
                        matrix[k][j] = -1;
                    }
                }
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(matrix[i][j] == -1){
                    matrix[i][j] += 1;
                }
            }
        }
    }

}
