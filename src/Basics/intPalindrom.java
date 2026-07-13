package Basics;

public class intPalindrom {
    public static void main(String[] args) {
        int num = 2332;
        int count = 0;
        int original = num;

        if (num == 0) {
            count = 1;
        } else {
            num = Math.abs(num); // handle negative numbers
            while (num != 0) {
                num /= 10;
                count++;
            }
        }

        System.out.println("Number of digits in " + original + " is: " + count);

    }
}
