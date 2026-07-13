package Array;

import java.util.ArrayList;
import java.util.Arrays;

public class LeaderInArray {
    public static void main(String[] args) {
        int [] arr = {10, 22, 12, 3, 0, 6};
        int [] ans = leaders(arr);
        System.out.println(Arrays.toString(ans));
    }
    public static int[] leaders(int[] nums){
        ArrayList<Integer> list = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        for(int i = nums.length-1; i>0; i--){
            if(nums[i] > max){
                max = nums[i];
                list.add(nums[i]);
            }
        }
        int [] ans = new int[list.size()];
        int n = list.size();
        for (int i = 0; i < ans.length; i++) {
            ans[i] = list.get(n-i-1);
        }
        return ans;
    }
}
