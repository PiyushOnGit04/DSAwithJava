package Recursion;

public class TowerofHanoi {
    public static void main(String[] args){
        hanoiTower(3,'A','B','C');
    }

    private static void hanoiTower(int n, char source, char helper, char destination) {
        if(n==0)return ;
        hanoiTower(n-1, source, destination, helper);
        System.out.println(source+"->"+destination);
        hanoiTower(n-1, helper, source, destination);
    }
}
