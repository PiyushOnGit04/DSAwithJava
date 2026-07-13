package Array;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int [] arr = {0,0,0,0,1,1,2,2,2,2,2,2,3,4,4,5,6};

        System.out.println(removeDup(arr));


    }
    public static int removeDup(int [] arr){
        int i = 0;
        for(int j = 1; j<arr.length ; j++){
            if(arr[i]!=arr[j]){
                i++;
                arr[i] = arr[j];
            }
        }
        int newLength = (i+1);
        for(int k = 0; k<newLength; k++){
            System.out.print(arr[k]+" ");
        }
        System.out.println();
        return i+1;
    }
}
