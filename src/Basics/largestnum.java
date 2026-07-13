package Basics;

public class largestnum {
    public static void main(String[] args) {
        int a = 3;
        int b = 15;
        int c = 110;

        int large ;
        large = a;
        if(b > a){
            large = b;
            if(c > b){
                large = c;
            }
        }
        else if(c > a){
            large = c;
        }
        System.out.println("Largest number is : "+large);
    }
}