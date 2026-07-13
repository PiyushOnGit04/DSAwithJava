package Strings;

public class LengthOfLongestSubstring {
    public static void main(String[] args) {
        String str = "pwwkew";
        System.out.println(lengthOfLongestSubstring(str));
    }
    public static int lengthOfLongestSubstring(String s){
        int len = s.length();
        int i = 0;
        int j = 1;
        int count = 1;
        int max = Integer.MIN_VALUE;
        while(j < s.length()){
            char c = s.charAt(j);
            String st = c + "";
            if(s.substring(i,j).contains(st)){
                i++;
                j = i+1;
                count = 1;
            }
            else{
                j++;
                count++;
                if(count > max){
                    max = count;
                }
            }
        }
        return max;
    }
}
