package BinarySearch;

public class Sqrt {
    public static void main(String[] args) {
        System.out.println(mySqrt(3));
    }
    public static int mySqrt(int x) {
        int low = 1;
        int high = x;
        int ans = 0;
        while(low<=high){
            int mid = low+(high-low)/2;
            if((mid*mid) == x){
                return mid;
            }            else if((mid*mid) < x){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
            if(low == high){
                return mid;
            }
        }
        return -1;
    }
}
