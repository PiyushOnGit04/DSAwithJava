package RecursionPractise;

public class MaxInArray {
    public static void main(String[] args) {
        int[] arr = {2,6,3,7,2,4,1,43,42,6,121,321};
        System.out.println(MaxInArray(arr, 0, Integer.MIN_VALUE));

    }
    public static int MaxInArray(int[] nums, int idx, int max){
        if(idx == nums.length) return max;
        max = Math.max(max, nums[idx]);
        return MaxInArray(nums, idx+1, max);
    }
}
