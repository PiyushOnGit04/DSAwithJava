package Array;

public class SecondMax {
    public static void main(String[] args) {
        int[] arr = {34,56,23,67,30,87,36,85,23,13,56};
        System.out.println("Second Largest element : "+getSecondMax(arr));

    }
    public static int getSecondMax(int[] arr){
        int max = Integer.MIN_VALUE;
        int sMax = Integer.MIN_VALUE;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>sMax && arr[i]!=max){
                sMax = arr[i];
            }
        }
        return sMax;
    }
}
