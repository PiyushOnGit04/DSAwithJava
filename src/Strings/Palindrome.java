package Strings;

public class Palindrome {
    public static void main(String[] args) {
        String str = "Never odd or even";
        StringBuilder gtr = new StringBuilder(str);
        gtr.reverse();
        int i = 0;
        int j = str.length()-1;
        boolean flag = true;  // string is palindrome
        while(i<j){
            if(str.charAt(i) != str.charAt(j)){
                flag = false;
                break;

            }
            i++;
            j--;

        }
        if(flag == false){
            System.out.println("Not Palindrome");
        }
        else{
            System.out.println("Palindrome");
        }
    }
}
