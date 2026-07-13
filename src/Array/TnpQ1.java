package Array;

import java.util.Arrays;

public class TnpQ1 {
    public static void main(String[] args) {
        int [] arr = {0,5,0,3};
        zeroMax(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void zeroMax (int [] nums){

        int oddMax = 0;
        for(int i = nums.length-1; i>=0; i--){
            if(nums[i] % 2 != 0 && nums[i] > oddMax){
                oddMax = nums[i];
            }
            if(nums[i] == 0){
                nums[i] = oddMax;
            }
        }

    }
}
