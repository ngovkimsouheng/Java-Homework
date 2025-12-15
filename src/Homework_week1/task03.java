package Homework_week1;

import java.util.Scanner;

public class task03 {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int number  = scanner.nextInt();
        int sum=0;
        for (int i=1; i<=number; i++) {
            int oddNumber = 2*i -1;
            sum+=oddNumber;
            System.out.println("odd number: " + oddNumber);
        }
        System.out.println("Sum of odd integers: " + sum);
    }
}
