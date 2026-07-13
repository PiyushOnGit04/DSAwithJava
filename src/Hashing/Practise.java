package Hashing;

import java.util.HashMap;

public class Practise {
    public static void main(String[] args) {
        int[] arr = {2,4,6,3,4,2,1,3,4,6};
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i<arr.length; i++){
            if(!map.containsKey(arr[i])){
                map.put(arr[i], 1);
            }
            else{
                int freq = map.get(arr[i]);
                map.put(arr[i], freq+1);
            }
        }
        System.out.println(map);

        HashMap<Character, Character> ch = new HashMap<>();
        ch.put('a', 'i');
        ch.put('a', 'f');
        System.out.println(ch.get('a'));
    }
    public static boolean isIsomorphic(String s, String t) {
        if(s.length() != t.length()) return false;
        HashMap<Character, Character> map = new HashMap<>();
        for(int i = 0; i<s.length(); i++){
            char sch = s.charAt(i);
            char tch = t.charAt(i);
            if(!map.containsKey(sch)) map.put(sch, tch);
            else{
                if(map.get(sch)!=tch) return false;
            }

        }
        return true;
    }
}
