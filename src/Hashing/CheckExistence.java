package Hashing;

import java.util.HashSet;

public class CheckExistence {
    public static void main(String[] args) {
        int[] nums = {5,2,1,5,67,3,2,6};
        HashSet<Integer> set = new HashSet<>();
        // put all the unique elements in the array
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        // check occurrence
        System.out.println(set.contains(67));
    }
}
