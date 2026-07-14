package Array.TwoDArray;

public class SearchInTwoDimMatrix {
    public static void main(String[] args) {
        int [][] matrix = {
                {1,3,5,7},
                {10,11,16,20},
                {23,30,34,60}
        };
        System.out.println(searchMatrix(matrix, 60)) ;
    }
    public static boolean searchMatrix(int[][] matrix, int target) {
        int low = 0;
        int high = matrix[0].length - 1;

        if (matrix[0][0] == target) return true;
        if (matrix[matrix.length - 1][high] == target) return true;

        while (low < matrix.length && matrix[low][high] < target) {
            low++;
        }

        if (low == matrix.length) return false;

        int low1 = 0;
        int high1 = matrix[0].length - 1;

        while (low1 <= high1) {
            int mid = low1 + (high1 - low1) / 2;

            if (matrix[low][mid] == target) return true;
            else if (matrix[low][mid] > target)
                high1 = mid - 1;
            else
                low1 = mid + 1;
        }

        return false;
    }
}
