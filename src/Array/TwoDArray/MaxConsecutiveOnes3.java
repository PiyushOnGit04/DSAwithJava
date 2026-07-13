package Array.TwoDArray;

public class MaxConsecutiveOnes3 {
    public static void main(String[] args) {
        int [] arr = {1,1,1,0,0,0,1,1,1,1,0};
        System.out.println(maxConsecutiveOnesFlips(arr, 3));
    }

    private static int maxConsecutiveOnesFlips(int[] nums, int k) {
        int i = 0;
        int j = 0;
        int zeros = 0;
        int maxLength = 0;
        while (j < nums.length) {
            if (nums[j] == 0) {
                zeros++;
            }

            while (zeros > k) {
                if (nums[i] == 0) {
                    zeros--;
                }
                i++;
            }

            maxLength = Math.max(maxLength, j - i + 1);
            j++;
        }

        return maxLength;
    }
}
