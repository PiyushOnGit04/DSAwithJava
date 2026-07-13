package BinarySearch;

    // duplicates present  AND if found return TRUE else FALSE

public class SearchInRotatedSorted2 {
    public static void main(String[] args) {

        int[] arr = {1,0,1,1,1};
        System.out.println(searchRotatedWithDuplicates(arr, 0));
        System.out.println();

    }
    public static boolean searchRotatedWithDuplicates(int[] nums, int target){

        int low = 0;
        int high = nums.length-1;
        int mid = -1;
        while(low <= high){
            mid = low + (high-low)/2;
            if(nums[mid]==target) return true;
            //left is sorted
            else if (nums[mid] == nums[low] && nums[mid] == nums[high]) {

                low = low+1;
                high = high-1;

            } else if(nums[mid] >= nums[low]){
                if(target >= nums[low] && target < nums[mid]){
                    high = mid-1;
                }
                else{
                    low = mid+1;
                }
            }
            //right is sorted
            else{
                if(target > nums[mid] && target<= nums[high]){
                    low = mid+1;
                }
                else{
                    high = mid-1;
                }
            }
        }
        return false;
    }
}
