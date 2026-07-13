package Recursion;

public class ReversingString {
    public static void main(String[] args) {
        String str = "hello";
        StringBuilder blank = new StringBuilder("");
        System.out.println(reversetring(str,str.length()-1, blank));
    }
    public static String reversetring(String s, int i, StringBuilder ans){
        if(i==-1)return ans.toString();
        ans.append(s.charAt(i));
        return reversetring(s, i-1, ans);
    }
}
