package PRACTICE;

public class Sumofdigitsofnum {
    public static void main(String[] args) {
        int n = 2451;
        System.out.println(n%10);
        System.out.println(n/10);
        int sum = 0;

        int[] arr = {1,12,-5,-6,50,3};
        System.out.println(findMaxAverage(arr, 4));
    }

    private static int  sumofdigits(int num) {
        if(num == 0) {
            return num;
        }
        return sumofdigits(num % 10) + sumofdigits(num/10);
    }
    public static double findMaxAverage(int[] nums, int k) {
        int i = 0;
        int j = k;
        double avg = 0;
        double maxAvg = Integer.MIN_VALUE;
        while(i < k){
            avg += nums[i];
            i++;
        }
        i = 0;
        avg /= k;
        while(j < nums.length){
            avg += (double) nums[j]/k;
            avg -= (double)nums[i]/k;
            maxAvg = Math.max(maxAvg, avg);
            i++;
            j++;
        }
        return maxAvg;
    }
}
