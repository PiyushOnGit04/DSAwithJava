package Array.SlidingWindowTwoPointer;

public class MaximumPoints {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        int k = 3;
        System.out.println(MaxPoints(arr, k));
    }
    public static int MaxPoints(int[] cardPoints, int k){
        int j = 0;
        int l = cardPoints.length-1;
        int points = 0;
        int maxPoints = 0;
        while(j < k){
            points += cardPoints[j];
            maxPoints = Math.max(points, maxPoints);
            j++;
        }
        j--;
        while(l >= cardPoints.length-k){
            points -= cardPoints[j];
            points += cardPoints[l];
            maxPoints = Math.max(points, maxPoints);
            j--;
            l--;
        }
        return maxPoints;
    }
}
