package Hashing;

import java.util.HashSet;

public class Hashsets {
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(1);
        hs.add(2);
        hs.add(1);
        System.out.println(hs.size());
        System.out.println(hs);
        System.out.println(!hs.contains(2));

        HashSet<Character> ch = new HashSet<>();
        String str = "pwwkew";
        for (int i = 0; i < str.length(); i++) {
            ch.add(str.charAt(i));
        }
        System.out.println(ch);
    }
}
