package Array.TwoDArray;
import java.util.Scanner;
public class GenerateSpiral {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of n in nxn matrix : ");
        int n = sc.nextInt();
        int[][] matrix = new int[n][n];
        generateSpiral(matrix);
    }

    private static void generateSpiral(int[][] arr) {
        int r = arr.length;
        int c = arr.length;
        int topRow = 0, rightCol = c-1, bottomRow = r-1, leftCol = 0;
        int totalElements = 0;
        int count = 1;
        while(totalElements < r*c){
            //topRow -> leftCol to rightCol
            for(int j = leftCol ; j<=rightCol; j++){
                arr[topRow][j] = count;
                count++;
            }
            topRow++;

            //rightCol -> topRow to bottomRow
            for(int i = topRow ; i<=bottomRow; i++){
                arr[i][rightCol] = count;
                count++;
            }
            rightCol--;
            //bottomRow -> rightCol to leftCol
            for(int j = rightCol ; j>=leftCol; j--){
                arr[bottomRow][j] = count;
                count++;
            }
            bottomRow--;
            //leftCol -> bottomRow to topRow
            for(int i = bottomRow ; i>=topRow; i--){
                arr[i][leftCol] = count;
                count++;
            }
            leftCol++;
            totalElements++;
        }
        printArray(arr);
    }

    public static void printArray(int[][]arr){
        for(int i = 0; i<arr.length; i++){
            for(int j = 0; j<arr[i].length; j++){
                System.out.print(arr[i][j]+"  ");
            }
            System.out.println();
        }
    }

}
