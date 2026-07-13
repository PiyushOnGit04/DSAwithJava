package Array;
import java.util.Scanner;
public class initialization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter no. of students : ");
        int n = sc.nextInt();
        int [] arr = new int[n];

        //input marks
        System.out.println("Enter students marks  : ");
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        //output
        for(int i = 0; i<n; i++){
            if(arr[i]<35){
                System.out.print("Roll no."+(i+1)+" ->"+arr[i]);
                System.out.println();
            }
        }

    }
}
