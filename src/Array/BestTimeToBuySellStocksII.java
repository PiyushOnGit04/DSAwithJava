package Array;

public class BestTimeToBuySellStocksII {
    public static void main(String[] args) {
        int[] arr = {7,1,5,3,6,4};
        System.out.println(maxProfit(arr));
    }
    public static int maxProfit(int[] prices) {
        int totalProfit = 0;
        int minSoFar = prices[0];
        int maxPft = 0;
        for(int i = 0; i<prices.length; i++){
            minSoFar = Math.min(minSoFar, prices[i]);
            maxPft = Math.max(maxPft, prices[i]-minSoFar);
            if(prices[i] > minSoFar){
                totalProfit += maxPft;
                minSoFar = prices[i];
            }
        }
        return totalProfit;
    }
}
