package Array;

public class TnpQ2 {
    public static void main(String[] args) {
        int [] heights = {1,8,6,2,5,4,8,3,7};
        System.out.println(mostWater(heights));
    }
    public static int mostWater(int [] heigths){
        int maxContain = 0;
        int area = 0;
        int i = 0;
        int j = heigths.length-1;
        int maxheight = 0;
        while(j>i){
            maxheight = Math.min(heigths[i], heigths[j]);
            area = maxheight*(j-i+1);
            maxContain = Math.max(area, maxContain);
            j--;
        }
        j = heigths.length-1;
        while(j>i){
            maxheight = Math.min(heigths[i], heigths[j]);
            area = maxheight*(j-i+1);
            maxContain = Math.min(area, maxContain);
            i++;
        }
        return maxContain;
    }
}
