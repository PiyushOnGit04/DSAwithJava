package Basics;
import java.util.Scanner;
public class fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 1;
        int next;
        System.out.println("Enter a number : ");
        int n = 5;
        for(int i = 0; i<n; i++){
            next = num1+num2;
            num1 = num2;
            System.out.println(num1 + " ");
        }
    }
}
