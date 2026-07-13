package RecursionPractise;

public class CountDigits {
    public static void main(String[] args) {
        int num = 45380;
        System.out.println(countDigits(num));
    }

    private static int countDigits(int num) {
        if(num==0) return 1;
        if(num < 1){
            return 0;
        }
        return 1+countDigits(num/10);
    }
}
