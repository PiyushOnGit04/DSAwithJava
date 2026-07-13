package LinkedList;

import java.util.ArrayList;

public class examples {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(8);
        nums.add(3);
        nums.add(7);
        nums.add(1);
        nums.add(8);
        nums.add(9);
//        System.out.println(nums.get(4));
        int s = Integer.MAX_VALUE;
        System.out.println(nums.get(0).equals(nums.get(4)));
    }
}
