package Strings;

public class toggle {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("piyush SAHNI");

        for(int i = 0; i<str.length();i++){

            if(str.charAt(i)==' '){
                System.out.print(' ');
            }

           else if(str.charAt(i)<90){
                int asci = (int)str.charAt(i);
                asci+=32;
                char ch = (char)asci;
                System.out.print(ch);
            }
            else{
               int asci = (int)str.charAt(i);
                asci-=32;
                char ch = (char)asci;
                System.out.print(ch);
            }
        }
    }
}
