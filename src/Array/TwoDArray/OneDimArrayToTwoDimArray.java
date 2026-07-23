package Array.TwoDArray;

public class OneDimArrayToTwoDimArray {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4};
        int m = 2;
        int n = 2;
        int [][] result = construct2DArray(arr, 2, 2);
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }
    }

        public static int[][] construct2DArray(int[] original, int m, int n) {
            int i = 0;
            int j = 0;
            int k = 0;
            int [][] ans = new int[m][n];

            while(i < original.length){
                while(k < n){
                    ans[j][k] = original[i];
                    k++;
                    i++;
                }
                k = 0;
                j++;
            }
            return ans;
        }

}
