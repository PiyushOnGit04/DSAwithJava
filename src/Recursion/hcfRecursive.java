package Recursion;

public class hcfRecursive {
    public static int HCF(int a , int b){
        if(a==0) return b;
        return HCF(b%a, a);
    }
    public static void main(String[] args) {
        System.out.println(HCF(38, 19));
    }
}
