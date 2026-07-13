package Array.TwoDArray;

public class SpiralMatrix {
    public static void main(String[] args) {

        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        printSpiralOrder(arr,3,3);
    }
    public static void printSpiralOrder(int[][]arr, int r , int c){
        int topRow = 0, rightCol = c-1, bottomRow = r-1, leftCol = 0;
        int totalElements = 0;
        while(totalElements < r*c){
            //topRow -> leftCol to rightCol
            for(int j = leftCol ; j<=rightCol; j++){
                System.out.print(arr[topRow][j]+" ");
            }
            topRow++;
            //rightCol -> topRow to bottomRow
            for(int i = topRow ; i<=bottomRow; i++){
                System.out.print(arr[i][rightCol]+" ");
            }
            rightCol--;
            //bottomRow -> rightCol to leftCol
            for(int j = rightCol ; j>=leftCol; j--){
                System.out.print(arr[bottomRow][j]+" ");
            }
            bottomRow--;
            //leftCol -> bottomRow to topRow
            for(int i = bottomRow ; i>=topRow; i--){
                System.out.print(arr[i][leftCol]+" ");
            }
            leftCol++;
            totalElements++;
        }
    }
}
