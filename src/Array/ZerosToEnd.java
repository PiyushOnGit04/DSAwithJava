package Array;

import java.util.Arrays;

public class ZerosToEnd {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 4, 0, 0, 3, 7, 2, 0};
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                swap(arr, i, j);
                j++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}