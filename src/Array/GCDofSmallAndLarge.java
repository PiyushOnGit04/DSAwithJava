package Array;

public class GCDofSmallAndLarge {
    public static void main(String[] args) {
        int [] arr = {7,5,6,8,3};
        System.out.println(findGCD(arr));
    }
    public static int findGCD(int[] nums) {
        int max = 0;
        int min = 1001;
        for(int i = 0; i<nums.length; i++){
            max = Math.max(nums[i], max);
            min = Math.min(nums[i], min);
        }
        if(min == max) return min;
        for(int i = min; i>=0; i--){
            if(max % i == 0) return i;
        }
        return 1;
    }
}
