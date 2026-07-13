package BitManipulation;

public class TwosPower {
    public static void main(String[] args) {
        System.out.println(powerOfTwo(3));

        int n = 10;
        n = n>>2;
        System.out.println(n);
        n = n<<2;
        System.out.println(n);
        System.out.println();
    }
    public static int powerOfTwo(int num){
        return 1<<num;
    }
}
