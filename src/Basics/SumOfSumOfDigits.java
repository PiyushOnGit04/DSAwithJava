package Basics;

public class SumOfSumOfDigits {
    public static void main(String[] args) {
        int num = 582109;
        int totalSum = 0;

        while (num > 0) {
            int currSum = 0;
            int temp = num;

            while (temp > 0) {
                currSum += temp % 10;
                temp /= 10;
            }

            totalSum += currSum;
            num /= 10;
        }

        System.out.println(totalSum);
    }
}