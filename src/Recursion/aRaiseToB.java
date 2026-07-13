package Recursion;
import java.util.*;
public class aRaiseToB {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.print("Enter Base: ");
      int a = sc.nextInt();
        System.out.print("Enter Exponent : ");
      int b = sc.nextInt();
        System.out.println(a+" raised to "+b+" is "+Power(a,b));
    }
    // In logn Time Complexity

    public static long Power(long a,int b){
        if(b==0) return 1;
        long half = Power(a, b/2);
        if(b%2==0) return half * half;
        else return a*half*half;
    }
}
