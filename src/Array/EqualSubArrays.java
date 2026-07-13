package Array;

public class EqualSubArrays {
    public static void main(String[] args){
        int[] arr = {7, 5, 10, 5, 10, 5, 2};
        System.out.println(equalSubArrays(arr));
    }

    public static int equalSubArrays(int[] arr){
        int[] suf = suffixSum(arr);
        int[] pref = prefixSum(arr);

        for(int i = 0; i < arr.length - 1; i++){
            if(pref[i] == suf[i + 1]){
                return i;
            }
        }
        return -1;
    }

    public static int[] suffixSum(int[] nums){
        int[] sufxSum = new int[nums.length];
        sufxSum[nums.length - 1] = nums[nums.length - 1];
        for(int i = nums.length - 2; i >= 0; i--){
            sufxSum[i] = nums[i] + sufxSum[i + 1];
        }
        return sufxSum;
    }

    public static int[] prefixSum(int[] nums){
        int[] prefix = new int[nums.length];
        prefix[0] = nums[0];
        for(int i = 1; i < nums.length; i++){
            prefix[i] = prefix[i - 1] + nums[i];
        }
        return prefix;
    }
}