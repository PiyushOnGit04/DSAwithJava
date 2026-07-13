package BinarySearch;
import java.util.*;
public class ABinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value to search : ");
        int x = sc.nextInt();
        int[] arr = {1,12,21,43,54,56,76,88,90};
        int n = arr.length-1;
        System.out.println(binarySearch(arr, x, 0, n));
    }
    public static int binarySearch(int[]arr, int target, int start, int end){
        int n = arr.length-1;
            int mid = start + (end - start) / 2;
        if (start > end) {
            return -1;
        }
        if(arr[mid] == target){
                return mid;
            }
            else{
                if(target > arr[mid]){
                   return binarySearch(arr, target, mid+1, end);
                }
                else{
                   return binarySearch(arr, target, start, mid-1);
                }
            }
    }
}
