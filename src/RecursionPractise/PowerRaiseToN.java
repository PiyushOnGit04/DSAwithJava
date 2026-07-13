package RecursionPractise;

public class PowerRaiseToN {
    public static void main(String[] args) {
        System.out.println(power(2, 3));
    }
    public static int  power(int n , int x){
        if(x==1) return n;
        return n*(power(n,x-1));
    }
}
