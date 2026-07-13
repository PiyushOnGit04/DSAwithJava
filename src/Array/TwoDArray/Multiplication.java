package Array.TwoDArray;

public class Multiplication {
    public static void main(String[] args) {
        int[][] arr = {
                {2,3,4},
                {1,2,6},
        };
        int[][] brr = {
                {3,4},
                {2,6},
                {1,2},
        };

        product(arr,brr);
        System.out.println(brr.length);
    }
    public static void product(int[][]arr, int[][]brr){
        int[][] ans = new int[arr.length][brr[0].length];
        int r1 = 2, c1 = 3;
        int r2 = 3, c2 = 2;
        for(int i = 0; i < r1; i++){
            for(int j = 0; j< c2; j++){
               for(int k = 0; k< c1; k++){
                   ans[i][j] += arr[i][k] * brr[k][j];
               }
            }
        }
        for(int m = 0; m<ans.length; m++){
            for(int n = 0; n<ans[m].length; n++){
                System.out.print(ans[m][n]+"  ");
            }
            System.out.println();
        }
    }
}
