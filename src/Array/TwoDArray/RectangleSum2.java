package Array.TwoDArray;

import java.util.Scanner;

public class RectangleSum2 {
    public static void main(String[] args) {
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

        System.out.println("Enter rectangle coordinates");
        System.out.println("Enter r1");
        int r1 = sc.nextInt();
        System.out.println("Enter c1");
        int c1 = sc.nextInt();
        System.out.println("Enter r2");
        int r2 = sc.nextInt();
        System.out.println("Enter c2");
        int c2 = sc.nextInt();
        System.out.println("Rectangle Sum : "+findSum2(arr,r1,c1,r2,c2));
    }

    public static void prefixSumMatrix(int [][] arr){
        for(int i = 0; i < arr.length; i++){
            for(int j = 1; j < arr[i].length; j++){
                arr[i][j] += arr[i][j-1];
            }
        }
    }



    public static int findSum2(int[][] arr, int l1, int r1, int l2, int r2) {

        int sum = 0;
        prefixSumMatrix(arr);
        for(int i = l1; i <= l2; i++){
            //r1 to r2 sum for row i
            if(r1 >= 1){
            sum += arr[i][r2] - arr[i][r1-1];
            }
            else{
                sum += arr[i][r2];
            }
        }


        return sum;
    }
}

