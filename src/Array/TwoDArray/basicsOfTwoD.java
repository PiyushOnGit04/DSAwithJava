package Array.TwoDArray;

import java.util.Scanner;

public class basicsOfTwoD {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("no. of rows");
        int r = sc.nextInt();
        System.out.println("no of columns");
        int c = sc.nextInt();

        System.out.println("enter "+r*c+" elements");

        int[][] arr = new int[r][c];

        for(int i = 0; i<arr.length; i++){
            for(int j = 0; j<arr[i].length; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i = 0; i<arr.length; i++){
            for(int j = 0; j<arr[i].length; j++){
                System.out.print(arr[i][j]+"  ");
            }
            System.out.println();
        }
    }
}
