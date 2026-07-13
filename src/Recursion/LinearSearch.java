package Recursion;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {2,5,7,4,1,8};
        System.out.println(linearSearch(arr,9,0));
    }
    public static int linearSearch(int[] nums, int x, int idx){
        if(idx == nums.length) return -1;
        else if(nums[idx] == x) return idx;
       return linearSearch(nums, x, idx+1);
    }
}
