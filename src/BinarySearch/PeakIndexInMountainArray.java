package BinarySearch;
import java.util.*;
public class PeakIndexInMountainArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,1,1,4,6,4,2,1};
        System.out.println("Peak index of the array is : "+peakIndex(arr));
    }
    public static int peakIndex(int[] arr){
        int low = 0;
        int high = arr.length-1;

        while(low<high){
            int mid = low + (high-low)/2;
            if(arr[mid]<arr[mid+1]){
                low = mid+1;
            }
            else{
                high = mid;
            }
        }
        return low;
    }

}
