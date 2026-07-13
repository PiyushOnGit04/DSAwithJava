package RecursionPractise;

public class GCDofNumbers {
    public static void main(String[] args) {
        int m = 32;
        int n = 48;
        int gcd = 0;
        for(int i = 1; i<Math.max(m,n)/2; i++){
            if(m%i==0 && n%i==0) gcd = i;
        }
        System.out.println(gcd);
    }
}
