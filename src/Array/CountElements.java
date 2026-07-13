package Array;
import java.util.Scanner;
public class CountElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = {52,54,23,65,21,65,86,21,32,16,86,45};

        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        System.out.print("Number of elements greater than "+num+" are : ");
        System.out.print(elementsGreater(arr,num));
        sc.close();

    }
    public static int elementsGreater(int[] arr, int x){
        int count = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>x){
                count++;
            }
        }
        return count;
    }

}
