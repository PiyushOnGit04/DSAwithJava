package Array;

import java.util.Arrays;

public class NextPermutation {

    public static void main(String[] args) {
        int [] arr = {3,1,2};
        int[] ans = nextPermutation(arr);
        System.out.println(Arrays.toString(ans));

//        int[] next = nextPermute(arr);
//        System.out.println(Arrays.toString(next));
    }

    public static int [] nextPermutation(int[] nums){

        int i = nums.length - 1;

        while(i > 0 && nums[i] <= nums[i-1]){
            i--;
        }

        int bp = i - 1;

        // if no breakpoint
        if(bp < 0){
            reversePartOfArray(nums,0,nums.length-1);
            return nums;
        }

        int jg = -1;

        for(int j = nums.length-1; j > bp; j--){
            if(nums[j] > nums[bp]){
                jg = j;
                break;
            }
        }

        int temp = nums[bp];
        nums[bp] = nums[jg];
        nums[jg] = temp;

        reversePartOfArray(nums, bp+1, nums.length-1);

        return nums;
    }
    public static int[] reversePartOfArray(int[] nums , int start, int end){

        int i = start;
        int j = end;

        while(i < j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }

        return nums;
    }
    public static int nextPermute(int[] nums){
        int i = nums.length;
        int bp = nums.length;
        while(i > 0){
            if(nums[i] > nums[i-1]){
                bp = i-1;
                break;
            }
            i--;
        }
        int jg = bp;
        for (int j = nums.length; j > bp; j--){
            if(nums[j] > nums[bp]){
                jg = j;
                break;
            }
        }
        int temp = nums[bp];
        nums[bp] = nums[jg];
        nums[jg] = temp;

return 00;
    }
}