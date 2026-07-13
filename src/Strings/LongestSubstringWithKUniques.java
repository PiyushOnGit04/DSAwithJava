package Strings;

import java.util.HashMap;

public class LongestSubstringWithKUniques {
    public static void main(String[] args) {
        String str = "aabacbebebe";
        System.out.println(str.length());
        System.out.println(longestKUniqueLength(str, 3));
    }
    public static int longestKUniqueLength(String s, int k){
        int maxlen = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        int i = 0;
        int j = 0;
        while(j<s.length()){
            char ch = s.charAt(j);
            if(map.size() <= k){

                map.put(ch, map.getOrDefault(ch, 0) + 1);
                j++;
                maxlen = Math.max(maxlen, j-i+1);
            }
            else{
                map.put(ch, map.getOrDefault(ch, 0) -1);
                if(map.get(ch) < 1){
                    map.remove(s.charAt(i));
                }
                i++;
            }
        }
        return maxlen;
    }
}
