package BitManipulation;

import static java.lang.Math.log;

public class a_basics {
    public static void main(String[] args) {
        int a = 51;      // 110011  --> 52
        double b = 2.7182826;      // 101010  --> 42
                         // 100010  --> 34 ans
//        System.out.println(a & b);

        // byte data type
        byte n = 127;
        n+=1;
        System.out.println(n);
        System.out.println(log(b));
    }
}
