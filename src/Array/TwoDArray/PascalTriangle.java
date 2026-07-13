package Array.TwoDArray;
import java.util.*;
public class PascalTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows : ");
        int n = sc.nextInt();
        pascalTriangle(n);
        int[][] triangle = pascalTriangle(n);

        // Print the triangle
        for (int[] row : triangle) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }


    }
    public static int[][] pascalTriangle(int n){
        int[][] pascal = new int[n][];
        for(int i = 0; i < n; i++){
            pascal[i] = new int[i + 1];
            for(int j = 0; j <=i; j++){

                if((j==0)||(i==j)){
                    pascal[i][j] = 1;
                }
                else{
                    pascal[i][j] = pascal[i-1][j-1]+pascal[i-1][j];
                }
            }
        }
        return pascal;
    }
}
