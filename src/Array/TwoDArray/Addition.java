package Array.TwoDArray;
import java.util.Scanner;
public class Addition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter first row");
        int r1 = sc.nextInt();
        System.out.println("enter first column");
        int c1 = sc.nextInt();

        System.out.println("enter second row");
        int r2 = sc.nextInt();
        System.out.println("enter second column");
        int c2 = sc.nextInt();

        int[][] arr1 = new int[r1][c1];
        int[][] arr2 = new int[r2][c2];

        System.out.println("Enter elements of first matrix ");
        for(int i = 0; i<arr1.length; i++){
            for(int j = 0; j<arr1[i].length; j++){
                arr1[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter elements of second matrix ");
        for(int i = 0; i<arr2.length; i++){
            for(int j = 0; j<arr2[i].length; j++){
                arr2[i][j] = sc.nextInt();
            }
        }
        add(arr1, arr2,r1,c1,r2,c2);
    }
    public static void add(int[][] arr1, int[][] arr2, int r1, int c1, int r2, int c2){
        if(r1 != r2 || c1 != c2){
            System.out.println("Invalid Input! addition not possible");
            return;
        }
        int [][] sum = new int[r1][c1];
        for(int i = 0; i< arr1.length;i++){
            for(int j = 0; j < arr1[i].length ;j++){

                sum[i][j] = arr1[i][j]+arr2[i][j];

            }
        }
        System.out.println("Addition matrix : ");
        printArray(sum);
    }
    static void printArray(int[][] arr){
        for(int i = 0; i<arr.length; i++){
            for(int j = 0; j<arr[i].length; j++){
                System.out.print(arr[i][j]+"  ");
            }
            System.out.println();
        }
    }
}
