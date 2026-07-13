package BinarySearch;

public class SquareRoot {
    public static void main(String[] args) {
        int num = 26;
        System.out.println(squareRoot(num));
    }

    private static int squareRoot(int num) {
        int low = 1;
        int high = num;
        int ans = 1;
        while(low<high){
            int mid = low+(high-low)/2;
            if(mid*mid == num) return mid;
            else if(mid*mid > num){
                high = mid-1;
            }
            else{
                ans = mid;
                low = mid+1;
            }
        }
        return ans;
    }
}
