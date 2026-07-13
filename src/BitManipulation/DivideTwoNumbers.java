package BitManipulation;

public class DivideTwoNumbers {
    public static void main(String[] args) {
        int dividend = 43;
        int divisor = 3;
        System.out.println(division(dividend, divisor));
    }

    private static int division(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        int quotient = 0;

        while (dividend >= divisor) {
            int i = 0;
            int num = 0;

            while (dividend >= num) {
                num = divisor * (1 << i);
                i++;
            }

            // Step back to the last valid multiple
            i--;
            num = divisor * (1 << (i - 1));

            dividend -= num;
            quotient += (1 << (i - 1));
        }

        return quotient;
    }
}