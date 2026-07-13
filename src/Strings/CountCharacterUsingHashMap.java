package Strings;

import java.util.HashMap;

public class CountCharacterUsingHashMap {
    public static void main(String[] args) {
        HashMap<Character, Integer> map = new HashMap<>();
        String word = "abccbaba";
        for (int i = 0; i < word.length(); i++) {
            map.put(word.charAt(i),map.getOrDefault(word.charAt(i), 0) + 1);
        }
        System.out.println(map);
    }
}
