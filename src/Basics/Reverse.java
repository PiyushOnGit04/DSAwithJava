package Basics;

public class Reverse {
    public static void main(String[] args) {
        int num = 3951;
        while(num!=0){
            System.out.print(num%10);
            num = num/10;
        }
    }
}
