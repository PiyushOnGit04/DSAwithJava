package Strings;
import java.util.Scanner;
public class StringBasics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your greetings : ");
        String greet = sc.nextLine();

//        System.out.println(greet);
//        String word  = "Keyboard";
//        System.out.println(word.charAt(2));

        String name = " Raghav Garg";
//        System.out.println(name.indexOf('a'));

        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());

        System.out.println(greet.concat(name));

        String str = "apple";
        String gtr = new String("apple");
        System.out.println(str.equals(gtr));    // true
        System.out.println(str==gtr);           // false




    }
}
