package BinarySearch;

public class FindMinimumInRotatedSortedArray {
    public static void main(String[] args) {
        int [] arr = {1,2,3};
        System.out.println(findMin(arr));
    }
    public static int findMin(int[] nums) {
        int low = 0;
        int high = nums.length-1;
        while(low <= high){
            int mid = low+(high-low)/2;
            if(mid == nums.length-1) return nums[0];

            if(nums[mid] > nums[mid+1]){
                return nums[mid+1];
            }
            else if(nums[mid] < nums[mid+1]){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return -1;
    }
}
