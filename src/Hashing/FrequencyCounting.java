package Hashing;

import java.util.HashMap;

public class FrequencyCounting {
    public static void main(String[] args) {
        int[] nums = {2,4,5,2,4,1,5,7,3,2,4,7,1,5,9};
        HashMap<Integer, Integer> map = new HashMap<>();
        int freq = 1;
        for (int i = 0; i < nums.length; i++) {

            if(!map.containsKey(nums[i])){
                map.put(nums[i] , freq);
            }
            else{
                map.put(nums[i], map.get(nums[i]) + 1);
            }
        }
        System.out.println(map);
        int n = 58;
        String s = "QjdkD";
       s =  s.toLowerCase();
        System.out.println(s);
        System.out.println((char) n);
    }
    public boolean isPalindrome(String s) {
        s =  s.toLowerCase();
        int i = 0;
        int j = s.length()-1;
        while(i < j){
            char chi = s.charAt(i);
            char chj = s.charAt(j);

            if(!Character.isLetterOrDigit(chi)){
                i++;
                continue;
            }
            if(!Character.isLetterOrDigit(chj)){
                j--;
                continue;
            }
            if(chi != chj) return false;
            i++;
            j--;
        }
        return true;
    }
}
