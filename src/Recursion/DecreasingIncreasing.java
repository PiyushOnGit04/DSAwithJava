package Recursion;

public class DecreasingIncreasing {
    public static void decInc(int n){
        if(n==1){
            System.out.print(1+" ");
            return;
        }
        System.out.print(n+" ");
        decInc(n-1);
        System.out.print(n+" ");
    }
    public static void main(String[] args) {
        decInc(5);
    }
}
