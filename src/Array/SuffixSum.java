package Array;

import java.util.Arrays;

public class SuffixSum {
    public static void main(String[] args) {
        int [] arr = {2,4,5,7,1,8,4,3};
        System.out.println(Arrays.toString(suffixSum(arr)));
    }
    public static int[] suffixSum(int[] nums){
        int[] sufxSum = new int[nums.length];
        sufxSum[nums.length-1] = nums[nums.length-1];
        for(int i = nums.length-2; i>=0; i--){
            sufxSum[i] = nums[i]+sufxSum[i+1];
        }
        return sufxSum;
    }
}
