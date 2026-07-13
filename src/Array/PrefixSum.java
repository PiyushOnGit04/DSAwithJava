package Array;

import java.util.Arrays;

public class PrefixSum {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        System.out.println(Arrays.toString(prefixSum(arr)));
    }
    public static int[] prefixSum(int[]arr){
        int sum = 0;
        for(int i = 1; i<arr.length; i++){
            sum = arr[i-1]+arr[i];
            arr[i] = sum;
        }
        return arr;
    }
}
