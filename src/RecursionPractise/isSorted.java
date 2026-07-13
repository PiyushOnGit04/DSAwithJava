package RecursionPractise;

public class isSorted {
    public static void main(String[] args) {
        int[] arr = {1,3,5,7};
        int[] brr = {3,4,6,1};
        System.out.println(isSort(arr, 0));
        System.out.println(isSort(brr, 0));
    }

    public static boolean isSort(int[] nums, int i ){
           if(i == nums.length-1) return true;
           if(nums[i] > nums[i+1]) return false;

           return isSort(nums, i+1);
    }
}
