package Array.SlidingWindowTwoPointer;

import java.util.HashSet;

public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println(longestSubstring(s));
    }
    public static int longestSubstring(String s){
        if(s.length()<=1) return s.length();
        int i = 0;
        int j = 0;
        int length = 0;
        int maxLength = 0;
        HashSet<Character> set = new HashSet<>();
        while(j<s.length()){
            if(!set.contains(s.charAt(j))){
                set.add(s.charAt(j));
                j++;
                length = j-i;
            }
            else {
                while (s.charAt(i) != s.charAt(j)) {
                    i++;
                }
                if(s.charAt(i) == s.charAt(j)){
                    set.remove(s.charAt(i));
                    i++;
                }
            }
               maxLength = Math.max(maxLength, length);
        }
        return maxLength;
    }
}
