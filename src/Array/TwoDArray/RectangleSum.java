package Array.TwoDArray;
import java.util.Scanner;
public class RectangleSum {
    public static void main(String[] args) {

        //Brute Force approach

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of rows : ");
        int r = sc.nextInt();
        System.out.println("Enter no. of columns : ");
        int c = sc.nextInt();
        int[][] arr = new int[r][c];

        System.out.println("Enter "+r*c+" elements");
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println(findSum(arr, 2,1,3,4));
    }
    public static int findSum(int[][]arr, int l1, int r1, int l2, int r2){
        int sum = 0;
        for(int a = l1; a <= l2; a++){
            for(int b = r1; b <= r2; b++){
                sum += arr[a][b];
            }
        }
        return sum;
    }
}
