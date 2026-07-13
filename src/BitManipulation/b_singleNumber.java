package BitManipulation;

public class b_singleNumber {
    public static void main(String[] args) {
        int [] nums = {1,2,3,2,3,4,4};
        System.out.println(singleNumber(nums));
    }
    public static int singleNumber(int[] nums){
        int ans = 0;
        for (int i = 0; i < nums.length ; i++) {
           ans =  ans ^ nums[i];
        }
        return ans;
    }
}
