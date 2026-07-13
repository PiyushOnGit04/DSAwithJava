package Basics;
import java.util.Scanner;
public class temperatureConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter temperature in Celsius : ");
        float celsius = sc.nextFloat();
        float fahrenheit = (9.0f/5)*celsius+32;
        System.out.println(fahrenheit + "°F");
    }
}
