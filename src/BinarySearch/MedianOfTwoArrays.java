package BinarySearch;

public class MedianOfTwoArrays {
    public static void main(String[] args) {
        int[] a = {1,3};
        int[] b = {2,4};
        System.out.println(median(a, b));
    }
    public static double median(int[] nums1, int[] nums2){
        double median = 0;
        int m = nums1.length;
        int n = nums2.length;
        int[] mergeSort = new int[m+n];
        int i = 0;
        int j = 0;
        int k = 0;
        while(i < nums1.length && j < nums2.length){
             if(nums1[i] < nums2[j]){
                 mergeSort[k] = nums1[i];
                 i++;
                 k++;
             }
             else{
                 mergeSort[k] = nums2[j];
                 j++;
                 k++;
             }
        }
        if((m+n) % 2 != 0){
            median = (mergeSort[k/2] + mergeSort[(k/2)+1])/2;
        }
        else{
            median = mergeSort[k/2]/2;
        }
        return median;
    }
}
