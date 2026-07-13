package Basics;

import static java.lang.Math.max;
import static java.lang.Math.min;

public class hcfOfTwoNumbers {
    public static int HCF(int a , int b){
        while(b!=0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public static void main(String[] args) {
        int a = 53;
        int b = 2;
        System.out.println("HCF : "+HCF(a,b));

    }
}
