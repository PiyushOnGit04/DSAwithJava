package Array;

import java.util.Arrays;

public class RearrangeElementsBySign {
    public static void main(String[] args) {
        int[] arr = {3,1,-4,-2,5,-3};

        System.out.println(Arrays.toString(arr));
    }
    public static int[] rearrangeArray(int[] nums){
        int n = nums.length;

        int [] ans = new int[n];

        int[] pos = new int[n/2];
        int[] neg = new int[n/2];
        int i = 0;
        int j = 0;
        int k = 0;
        while (k < n){
            if(nums[k] < 0){
                neg[i] = nums[k];
                i++;
            }
            else{
                pos[j] = nums[k];
                j++;
            }
            k++;
        }
        int a = 0;
        int b = 0;
        int c = 0;
        while(c < n){
            if(c % 2 == 0){
                ans[c] = pos[a];
                a++;
            }
            else{
                ans[c] = neg[b];
                b++;
            }
            c++;
        }
        return ans;
    }
}
