package Strings;

import java.util.HashMap;
import java.util.HashSet;

public class firstUniqueCharacter {
    public static void main(String[] args) {
        String str = "loveleetcode";
        System.out.println(firstUniqChar(str));

        String ransom = "aab";
        String magazine = "aaabb";
        System.out.println(canConstruct(ransom, magazine));
    }
    public static int firstUniqChar(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0; i<s.length(); i++){
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c,0)+1 );
        }
        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(map.get(ch)==1)return i;
        }
        return -1;
    }
    public static boolean canConstruct(String ransomNote, String magazine) {
        if(ransomNote.length() > magazine.length())return false;
        int[] rans = new int[26];
        int[] magz = new int[26];
        for(int i = 0; i<ransomNote.length(); i++){
            char ch = ransomNote.charAt(i);
            rans[ch-'a']++;
        }
        for(int i = 0; i<magazine.length(); i++){
            char ch = magazine.charAt(i);
            magz[ch-'a']++;
        }
        for(int i = 0; i<26; i++){
            if(rans[i] > magz[i]) return false;
        }
        return true;
    }
}
