package Array;

import java.util.Arrays;

public class PassingArrayToFunctions {
    public static void main(String[] args) {
        int[] arr = {1,3,3,4,5,6};
        System.out.println("Array before change : "+Arrays.toString(arr));

        changeElement(arr,1,2);
        System.out.println("Array after change  : "+Arrays.toString(arr));

    }
    public static void changeElement(int[] arr, int index, int num){
       arr[index] = num;
    }
}
