package BinarySearch;

public class KokoEatingBananas {
    public static void main(String[] args) {
        int[] piles = {30, 11, 23, 4, 20};
        System.out.println(maxBananaPerHour(piles, 6));
    }
    public static int maxBananaPerHour(int[] pile, int hours){
        int k = 0;
        int[] bananas = new int[pile.length];

        long sum = Integer.MAX_VALUE;
        int maxPile = 0;
        for (int i = 0; i < pile.length; i++) {
            maxPile = Math.max(maxPile, pile[i]);
        }
        int low = 0;
        int high = maxPile;
        while(sum > hours){
            k++;
            for(int i = 0; i<pile.length; i++){
                bananas[i] = Math.ceilDiv(pile[i], k);
            }
            sum = 0;
            for (int i = 0; i < bananas.length; i++) {
                sum += bananas[i];
            }

        }
        return k;
    }
}
