package PRACTICE;

import java.util.Arrays;

public class ntoOneNumbers {
    public static void main(String args[]) {
         int y = 10;
         if (y == 10) {
            System.out.println(y);
             }
        }


    private static void printNtoOne(int n) {

        if(n == 0) return;
        printNtoOne(n-1);
        System.out.println(n);
    }
}
