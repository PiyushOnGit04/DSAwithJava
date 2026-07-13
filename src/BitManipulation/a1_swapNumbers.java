package BitManipulation;

public class a1_swapNumbers {
    public static void main(String[] args) {
        int a = 3;
        int b = 5;
        System.out.println(a+"   "+b);
        a = a^b;
        b = a^b;
        a = a^b;
        System.out.println(a+"   "+b);

        int n = 4;
        System.out.println(~n);
    }
}
