package Array;

public class MajorityElementI {
    public static void main(String[] args) {
       int[] arr = {3,5,5,6,5,5,7,5,5,1};
        System.out.println(majority(arr));
    }
    public static int majority(int[] nums){

        int n = nums.length;
        int count = 0;
        int j = 0;
        for(int i = 0; i<n; i++){
            int ele = nums[j];
            if(nums[i]==ele){
                count++;
            }
            else{
                count--;
            }
            if(count==0){
                j = i;
            }
        }
        return nums[j];
    }
}
