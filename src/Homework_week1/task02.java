package Homework_week1;
import java.util.Scanner;
public class task02 {
    public static void main(String[] args) {
        //Write a Java program to convert temperature from Fahrenheit to Celsius degree.
        Scanner sc = new Scanner(System.in);

        System.out.print("Input a degree in Fahrenheit: ");
        double fahrenheit = sc.nextDouble();

        double celsius = (5.0 / 9.0) * (fahrenheit - 32);

        System.out.println(fahrenheit + " degree Fahrenheit is equal to " + celsius + " in Celsius");
    }
}
