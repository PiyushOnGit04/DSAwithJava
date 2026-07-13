package Basics;

import java.util.HashMap;

public class ClimbStairs {
    public static void main(String[] args) {
        System.out.println(climbStairs(5));
        HashMap<Integer, Integer> map = new HashMap<>();
        
    }
    public static int climbStairs(int n) {
        int m = n+1;
        if(n == 1 || n == 0){
            return 1;
        }
        int ans = climbStairs(n-1) + climbStairs(n-2);
        return ans;
    }
}
