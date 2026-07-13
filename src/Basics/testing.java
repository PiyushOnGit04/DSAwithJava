package Basics;

import java.util.ArrayList;

public class testing{
    public static void main(String[] args) {
        int[] arr = {3,6,4,3,4,2,6};
//        System.out.println(singleNumber(arr));
        System.out.println(Integer.MIN_VALUE);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        
        System.out.println(list.reversed());
        list.reversed();
        System.out.println(list);
        char ch = 'a';
        System.out.println("testing code below");
        System.out.println((int)ch);
    }
    public static int singleNumber(int[] nums) {
            int result = 0;

            for (int i = 0; i < nums.length; i++) {
                result = result ^ nums[i];
            }

            return result;
        }

}