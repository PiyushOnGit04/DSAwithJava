package Array.MaxSubarray;

public class MaximumSubArray {
    public static void main(String[] args) {
        int [] arr = {-1,-4,2,-4,-3,1,-5,3,0,-1};
        int n = arr.length;
        int maxSum = Integer.MIN_VALUE;

        for(int i = 0; i<n; i++){
            int currentSum = 0;
            for(int j = i; j<n;j++){
                currentSum += arr[j];
                maxSum = Math.max(currentSum, maxSum);
            }
        }
        System.out.println(maxSum);
    }
}
