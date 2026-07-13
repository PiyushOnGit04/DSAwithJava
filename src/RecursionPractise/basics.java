package RecursionPractise;

public class basics {
    public static void main(String[] args) {
        counting(10);
    }
    public static void counting(int n){
        if(n==0) return;
         counting(n-1);
        System.out.println(n);
    }
}
