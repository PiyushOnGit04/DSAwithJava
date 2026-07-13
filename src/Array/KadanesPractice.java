package Array;

public class KadanesPractice {
    public static void main(String[] args) {
        int[] arr = {4,-4,6,-3,6,-3,-6,2,7,-1,4};
        System.out.println(kadanes(arr));
        System.out.println(maxSubArray(arr));
    }
    public static int kadanes(int[] nums){
        int maxSum = Integer.MIN_VALUE;
        int currentSum = 0;

        for(int i = 0; i<nums.length; i++){

            currentSum = currentSum + nums[i];

            if(currentSum > maxSum){
                maxSum = currentSum;
            }

            if(currentSum < 0){
                currentSum = 0;
            }
        }
        return maxSum;
    }
    public static int maxSubArray(int[] nums) {
        int current = nums[0];
        int max = nums[0];

        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            max = Math.max(max, current);
        }

        return max;
    }
}
