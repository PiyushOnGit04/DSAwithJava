package Array;

public class SumOfRange {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        System.out.println(sumOfRange(arr, 0, 3)); // Output: 22
    }

    public static int sumOfRange(int[] nums, int start, int end){
        int[] prefix = prefixSum(nums);
        return prefix[end] - (start > 0 ? prefix[start - 1] : 0);
    }

    public static int[] prefixSum(int[] nums){
        int[] prefix = new int[nums.length];
        prefix[0] = nums[0];
        for(int i = 1; i < nums.length; i++){
            prefix[i] = prefix[i - 1] + nums[i];
        }
        return prefix;
    }
}