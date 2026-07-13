package Recursion;

import java.util.Arrays;

public class test {
    public static void main(String[] args) {
        int[] arr = {2,4,5,6,3,6,8,7};
        System.out.println(Arrays.toString(prefixSumArray(arr)));
    }
    public static int[] prefixSumArray(int[] arr){
        int [] prefSum = new int[arr.length];
        prefSum[0] = arr[0];
        for(int i = 1; i<arr.length; i++){
            prefSum[i] = prefSum[i-1] + arr[i];
        }
        return prefSum;

    }
}
