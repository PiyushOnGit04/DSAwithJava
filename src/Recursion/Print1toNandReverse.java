package Recursion;

public class Print1toNandReverse {
    public static void countToN(int n){
        if(n==0){
            return;
        }
        countToN(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        countToN(10);
    }
}
