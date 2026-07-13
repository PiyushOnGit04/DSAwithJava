package Array;

public class SingleElementInSortedArray {
    public static void main(String[] args) {
        int[] arr = {1,1,2,3,3,4,4,5,5};
//        System.out.println(SingleElement(arr));
        System.out.println(singleNonDuplicate(arr));
    }
    public static int SingleElement(int[] nums){
        int i = 0;
        int j;
        while(i < nums.length-1){
            j = i+1;
            if(nums[i] != nums[j]){
                return nums[i];
            }
            i+=2;
        }
        return nums[i];  // if the single element is at last
    }

        public static int singleNonDuplicate(int[] nums) {
            int low = 1;
            int high = nums.length-1;
            while(low <= high){
                int mid = low+(high-low)/2;
                int next = mid+1;
                int prev = mid-1;
                if(nums[mid] != nums[prev] && nums[mid] != nums[next]){
                    return nums[mid];
                }
                else if(nums[mid] == nums[prev]  && mid % 2 != 0){
                    low = mid+1;
                }
                else if(nums[mid] == nums[next]  && mid % 2 == 0){
                    high = mid-1;
                }
            }
            return nums[nums.length-1];
        }
}
