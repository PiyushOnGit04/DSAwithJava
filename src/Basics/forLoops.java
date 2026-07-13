package Basics;

import java.util.Scanner;

public class forLoops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = sc.nextInt();
        for(int i = 0; i<n; i++){
            System.out.println("Hello World");
        }
    }
}
