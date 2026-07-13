package Basics;
import java.util.Scanner;
public class Intro{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Please Enter a number ");
        int num = sc.nextInt();
        System.out.println("Number is : "+num);

        String word = sc.next();
        System.out.println(word);

        String sentence = sc.nextLine();
        System.out.println(sentence);

        sc.close();
    }
}