package Array.TwoDArray;

public class rotateImage {
    public static void main(String[] args) {
        int [][] matrix = {
                {1,2,3} ,
                {4,5,6} ,
                {7,8,9} ,
        };

        rotate2DArray(matrix);

        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }


    public static void rotate2DArray(int[][] arr){
        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr[i].length; j++){
                swap(arr, i, j);
            }
        }
        reverse(arr);
    }

    public static void reverse(int[][]arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[i][n - 1 - j];
                arr[i][n - 1 - j] = temp;
            }
        }

    }
    public static void swap(int[][] arr, int i, int j){
        int n = arr.length;
        int temp = arr[i][j];
        arr[i][j] = arr[j][i];
        arr[j][i] = temp;
    }
}
