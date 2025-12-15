package Homework_week1;

import java.util.Scanner;

public class task04 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        double firstNumber , secondNumber;
        System.out.print("Enter first number :");
        firstNumber = scan.nextDouble();
        System.out.print("Enter second number :");
        secondNumber = scan.nextDouble();
        System.out.println("""
        1.[+]
        2.[-]
        3.[*]
        4.[/]
        5.[%]
        """);
        System.out.print("Enter number to choose an operation: ");
        int choises = scan.nextInt();
        switch (choises) {

            case 1 -> {
                System.out.println(+firstNumber +"+" +secondNumber +"="+(firstNumber+secondNumber));
            }

            case 2 -> {
                System.out.println(+firstNumber +"-" +secondNumber +"="+(firstNumber-secondNumber));
            }

            case 3 -> {
                System.out.println(+firstNumber +"*" +secondNumber +"="+(firstNumber*secondNumber));
            }

            case 4 -> {
                if(secondNumber==0) {
                    System.out.println("cannot divide by zero");
                }
                else {
                    System.out.println(+firstNumber +"/" +secondNumber +"="+(firstNumber/secondNumber));
                }
            }

            case 5 -> {
               if(secondNumber==0) {
                   System.out.println("cannot remainder by zero");
               }else {
                   System.out.println(+firstNumber +"%" +secondNumber +"="+(firstNumber%secondNumber));
               }
            }

            default -> {
                System.out.println("invalid choises");
            }
        }


    }
}
