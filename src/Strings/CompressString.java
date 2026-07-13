package Strings;

public class CompressString {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("aaabbccccccdddd");
        StringBuilder gtr = new StringBuilder();  // empty string
        int count = 1;
        for(int i = 1; i<str.length();i++){

            if(str.charAt(i)==str.charAt(i-1)){
                count++;
            }
            else{
                gtr.append(str.charAt(i-1));
                gtr.append(count);
                count = 1;
                
            }
        }
        gtr.append(str.charAt(str.length()-1));
        gtr.append(count);
        System.out.println(gtr);

    }
}
