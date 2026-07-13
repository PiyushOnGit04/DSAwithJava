package Array;
import java.util.Scanner;
public class linearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter element to Search : ");
        int x = sc.nextInt();


        int arr[] = {23,56,65,32,12,66,94,73,47,18};
        System.out.println(searchLinear(arr,x));
        sc.close();
    }
    static int searchLinear(int[] arr, int element){
        for(int i = 0; i<arr.length; i++){
            if(arr[i] == element){
                System.out.print("Element found at index : ");
                return i;
            }
        }
        System.out.println("Element not Found!");
        return -1;
    }
}
