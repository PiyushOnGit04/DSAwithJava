package BitManipulation;

public class OnesTwosComplement {
    public static void main(String[] args) {

        int a = 5;
        // 1's Complement
        System.out.println(~a);
        // 2's Complement         = -a
        System.out.println(~a+1);

        int b = 7;
        // 1's Complement
        System.out.println(~b);
        // 2's Complement         = -b
        System.out.println(~b+1);
    }
}
