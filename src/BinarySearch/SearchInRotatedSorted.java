package BinarySearch;

public class SearchInRotatedSorted {
    public static void main(String[] args){
        int[] arr = {7, 8, 9, 1, 2, 3, 4, 5, 6};
        System.out.println(searchRotated(arr, 1));
    }
    public static int searchRotated(int[] nums, int x){

        int low = 0;
        int high = nums.length-1;
        int mid = -1;
        while(low <= high){
             mid = low + (high-low)/2;
            if(nums[mid]==x) return mid;
            //left is sorted
            else if(nums[mid] >= nums[low]){
                if(x >= nums[low] && x < nums[mid]){
                    high = mid-1;
                }
                else{
                    low = mid+1;
                }
            }
            //right is sorted
            else{
                if(x > nums[mid] && x<= nums[high]){
                    low = mid+1;
                }
                else{
                    high = mid-1;
                }
            }
        }
        return mid;
    }
}
