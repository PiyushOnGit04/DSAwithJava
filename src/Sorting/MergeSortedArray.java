package Sorting;

public class MergeSortedArray {
    public static void main(String[] args) {
        int [] arr1 = {2,4,6,0,0,0};
        int [] arr2 = {1,2,7};
        merge(arr1, arr1.length, arr2, arr2.length);
    }
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = nums2.length-1;
        int j = nums1.length-1;
        int k = nums1.length-1;
        while(k > 0 && nums1[k] == 0){
            k--;
        }
        while(k > 0){
            if(nums1[k] > nums2[i]){
                nums1[j] = nums1[k];
                j--;
                k--;
            }
            else{
                nums1[j] = nums2[i];
                i--;
                j--;
            }
        }
    }
}
