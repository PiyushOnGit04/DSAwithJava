package Strings;

import java.util.HashMap;

public class SubstringContainingAllThreeCharacters {
    public static void main(String[] args) {
        String str = "aaacb";
        int count = 0;
        int n = str.length();
        int i = 0;
        int j = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        while(i < str.length()){
            map.put(str.charAt(j), map.getOrDefault(str.charAt(j), 0)+1);
            j++;
            if(map.size() == 3){
                count += n-j;
            }
            i++;
        }
        System.out.println(count);
    }
}
