package Array.MaxSubarray;

public class KadanesAlgo {   // O(n) time complexity
    public static void main(String[] args) {
        int [] arr = {-3,-4,4,-1,-2,1,5,-2};

        int max = Integer.MIN_VALUE;
        for(int i = 0; i<arr.length; i++){
            int currentSum ;
            if(arr[i]>max){
                max += arr[i];
                if(arr[i]>=0){
                    max += arr[i];
                }

            }
        }
        System.out.println(max);
    }
}
