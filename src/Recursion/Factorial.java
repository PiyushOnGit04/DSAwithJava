package Recursion;

import java.util.Scanner;

public class Factorial {
   public static int factorial(int n) throws Exception{
       if(n<0){
           System.out.println("Invalid Input");
       }
       if(n==1 || n==0){
           return 1;
       }
       return n*factorial(n-1);
   }
    public static void main(String[] args) throws Exception{
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
       int num = sc.nextInt();
        System.out.println("factorial of the number is "+factorial(num));
        sc.close();
    }
}
