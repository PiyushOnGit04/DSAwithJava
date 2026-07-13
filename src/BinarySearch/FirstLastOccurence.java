package BinarySearch;

public class FirstLastOccurence {
    public static void main(String[] args) {
        int[] arr = {1,4,5,5,5,5,9,13};
        System.out.println(firstOccur(arr, 5));
    }
    public static int firstOccur(int[] nums, int x){
        int low = 0;
        int high = nums.length-1;
        int first = -1;
        while(low <= high){
            int mid = low+(high-low)/2;
            if(nums[mid] == x){
                first = mid;
                low = mid+1;
            }
            else if(nums[mid] > x){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return first;
    }
}
