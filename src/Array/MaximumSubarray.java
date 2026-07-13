package Array;

public class MaximumSubarray {
    public static void main(String[] args) {
        int[] arr = {-8,-6,-5};
        System.out.println(maxSubArray(arr));
    }
    public static int maxSubArray(int[] nums) {
        int n = nums.length;
        int max = Integer.MIN_VALUE;
        for(int i = 0; i<n; i++){
            int sum = 0;
            for(int j = 0; j<n ; j++){
                sum = nums[j]+sum;
                if(sum > max){
                    max = sum;
                }
            }
        }
        return max;
    }

}
