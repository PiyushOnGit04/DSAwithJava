package Array;

public class sumOfElements {
    public static void main(String[] args) {
        int arr[] = {23,14,14,54,34,64,32,56};
        System.out.println("sum of all the elements : "+sumofElements(arr));

    }
    static int sumofElements(int[] arr){
        int sum = 0;

        for(int i = 0 ; i<arr.length; i++){
            sum += arr[i];
        }
        return sum;
    }
}
