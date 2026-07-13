package Array;

public class SearchInsertPosistion {
    public static void main(String[] args) {
        int[] arr = {1,3};
        System.out.println(searchInsert(arr,2));
    }
    public static int searchInsert(int[] nums, int target) {
        int low = 0;
        int high = nums.length-1;
        int mid = 0;
        while(low<=high){
            mid = low+(high-low)/2;
            if(nums[mid] == target){
                return mid;
            }
            else if(target > nums[mid]){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        if(target > nums[mid]){
            return mid+1;
        }
        else{
            return mid;
        }
    }
}
