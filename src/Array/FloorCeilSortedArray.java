package Array;
import java.util.Arrays;
import java.util.Scanner;
public class FloorCeilSortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Target : ");
        int target = sc.nextInt();
        int[] arr = {10,20,30,40,50,60};
        System.out.println(FloorOfElement(arr, target));
        System.out.println(CeilOfElement(arr, target));
    }

    public static int FloorOfElement(int[] nums, int target){
         int low = 0;
         int high = nums.length-1;
         while(low<=high){
             int mid = low+(high-low)/2;
             if(nums[mid] == target) return nums[mid];
             else if (nums[mid] > target) {
                 high = mid-1;
             }
             else{
                 low = mid+1;
             }
             if(low == high){
                 return nums[--low];
             }
         }

         return -1;
    }
    public static int CeilOfElement(int[] nums, int target){
        int low = 0;
        int high = nums.length-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(nums[mid] == target) return nums[mid];
            else if (nums[mid] > target) {
                high = mid-1;
            }
            else{
                low = mid+1;
            }
            if(low == high){
                return nums[low];
            }
        }
        return -1;
    }
}
