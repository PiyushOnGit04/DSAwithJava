package BinarySearch;

public class ValidSquare {
    public static void main(String[] args) {
        System.out.println(isPerfectSquare(4));
    }
    public static boolean isPerfectSquare(int num) {
        long low = 0;
        long high = num;
        while(low < high){
            long mid = low+(high-low)/2;
            long sq = mid*mid;
            if(sq == num) return true;
            else if(sq > num) high = mid;
            else low = mid+1;
        }
        return false;
    }
}
