package Array;

import java.util.Arrays;

public class TnpQ3 {
    public static void main(String[] args) {
        int [] arr = {1, 2, 3, 4};
        rotateByOne(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void rotateByOne(int[] nums){
        reverseArray(nums, 0, nums.length-1);
        reverseArray(nums, 1, nums.length-1);  
    }
    public static void reverseArray(int[] nums, int start, int end){
        while(start < end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
