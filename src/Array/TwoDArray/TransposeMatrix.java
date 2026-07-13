package Array.TwoDArray;
import java.util.*;

public class TransposeMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Rows");
        int m = sc.nextInt(); // rows
        System.out.println("Columns");
        int n = sc.nextInt(); // columns

        int[][] arr = new int[m][n];

        System.out.println("Elements");
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        // Transpose
        int[][] ans = new int[n][m];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                ans[j][i] = arr[i][j];
            }
        }

        System.out.println("Transpose");
        // Print transposed matrix
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                System.out.print(ans[i][j] + "  ");
            }
            System.out.println();
        }
    }
}