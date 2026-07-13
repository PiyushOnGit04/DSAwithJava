package BinarySearch;
import java.util.Scanner;
public class FirstAndLastOccurence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {7,7,7,7};
        System.out.print("Enter target element : ");
        int target = sc.nextInt();
        System.out.println(firstOccurence(arr, target)+", "+lastOccurence(arr,target));
    }
    public static int firstOccurence (int[] nums, int target) {
            int start = 0;
            int end = nums.length-1;

            //stores index of first occurence
            int first = -1;
            while(start <= end){
                int mid = start + (end - start)/2;
                if(nums[mid]==target){
                    first = mid;
                    end = mid - 1;
                }
                else if(nums[mid]>target){
                    end = mid -1;
                }
                else{
                    start = mid + 1;
                }
            }
            return first;
    }
    public static int lastOccurence (int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;

        //stores index of last occurence
        int last = -1;
        while(start <= end){
            int mid = start + (end - start)/2;
            if(nums[mid]==target){
                last = mid;
                start = mid + 1;
            }
            else if(nums[mid]>target){
                end = mid -1;
            }
            else{
                start = mid + 1;
            }
        }
        return last;
    }
}
