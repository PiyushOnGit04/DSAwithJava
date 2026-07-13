package Hashing;

import java.util.HashSet;

public class CheckAnagrams {
    public static void main(String[] args) {
        String a = "aacc";
        String b = "ccac";
        System.out.println(isAnagram(a,b));
    }
    public static boolean isAnagram(String s, String t){
        if(s.length() != t.length()) return false;
        HashSet<Character> chars = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            chars.add(s.charAt(i));
        }
        for (int i = 0; i < t.length(); i++) {
            if(chars.contains(t.charAt(i))){
                chars.remove(t.charAt(i));
            }
        }
        if(!chars.isEmpty()) return false;
        return true;
    }
}
