package Array.SlidingWindowTwoPointer;

public class MaximumPointsfromCards {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,1};
        System.out.println(maxScore(arr , 3));
    }
    public static int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int lsum = 0;
        for (int i = 0; i < k; i++) {
            lsum = lsum + cardPoints[i];
        }
        int j = 1;
        int rsum = 0;
        int totalPoints = lsum;
        int maxPoints = totalPoints;
        for (int i = n-1; i >= n-k ; i--) {
            rsum = rsum + cardPoints[i];
            lsum = lsum - cardPoints[k-j];
            totalPoints = lsum + rsum;
            if(totalPoints > maxPoints){
                maxPoints = totalPoints;
            }
            j++;
        }
        return maxPoints;
    }
}
