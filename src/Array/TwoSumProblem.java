package Array;

import java.util.Arrays;
import java.util.HashMap;


public class TwoSumProblem {
    public static void main(String[] args) {
        int[] arr = {3,2,4};
        System.out.println(Arrays.toString(twoSum(arr, 6)));
    }
    public static int[] twoSum(int[] nums, int target) {
        int [] ans = new int[2];
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }
        for(int i = 0; i<nums.length; i++){
            int dif = target - nums[i];
            if(map.containsKey(dif) && map.get(dif) != i){
                ans[0] = i;
                ans[1] = map.get(dif);
                return ans;
            }
        }
        return ans;
    }
}
