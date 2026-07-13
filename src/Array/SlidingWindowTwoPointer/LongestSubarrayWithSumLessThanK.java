package Array.SlidingWindowTwoPointer;

public class LongestSubarrayWithSumLessThanK {
    public static void main(String[] args) {
        int[] arr = {10, -5, -5};
        System.out.println(LongestSubarrayLength(arr, 5));
    }
    public static int LongestSubarrayLength(int[] nums, int k){
        int i = 0;
        int j = 0;
        int sum = 0;
        int maxLength = 0;
        while(i < nums.length && j< nums.length){
            sum += nums[j];
            while(sum >= k){
                sum -= nums[i];
                i++;
            }
            maxLength = Math.max(maxLength, j-i+1);
            j++;
        }
        return maxLength;
    }
}
