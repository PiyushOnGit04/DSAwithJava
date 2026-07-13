package Array;

public class MaxConsecutiveOnes1 {
    public static void main(String[] args) {
        int [] arr = {0,1};
        System.out.println(findMaxOnesLength(arr));
    }
    public static int findMaxOnesLength(int [] nums){
        if(nums.length == 1 && nums[0] == 1)return 1;
        if(nums.length == 1 && nums[0] == 0)return 0;
        int i = 0;
        int j = 0;
        int count = 0;
        int max = 0;
        while(j<nums.length){
            if(nums[j] == 1){
                count++;
                if(count > max){
                    max = count;
                }
            }
            else{
                i++;
                count = 0;
            }
            j++;
        }
        return max;
    }
}
