package Array;
// Program to count number of subarray with sum less than or equal to goal
public class BinarySubarraySum {
    public static void main(String[] args) {
        int [] arr = {1,0,1,0,1};
        System.out.println(numSubarraysWithSum(arr,2));
    }
     public static int numSubarraysWithSum(int[] nums, int goal) {
        int l = 0;
        int r = 0;
        int sum = 0;
        int count = 0;
        while(r < nums.length){
            sum += nums[r];
            if(sum > goal){
                sum += nums[l];
                l++;
            }
            count = r-l+1;
            r++;
        }
        return count;
    }
}
