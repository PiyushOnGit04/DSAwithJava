package Array;

public class MaxElement {
    public static void main(String[] args) {
        int arr[] = {34,-3,65,23,67,54,65,77,86,43,-706,80};
        int maxElement = findMax(arr);
        System.out.print("Biggest element is "+maxElement);
        long max = 9999999999L;
    }

     public static int findMax(int[] arr) {
         int max = arr[0];
         for(int i = 1; i<arr.length; i++){
             if(arr[i]>max){
                 max = arr[i];
             }
         }
         return max;
    }
}
