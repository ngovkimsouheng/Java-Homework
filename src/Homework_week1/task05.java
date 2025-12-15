package Homework_week1;

import java.util.Scanner;

public class task05 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input distance in meters: ");
        double distance = sc.nextDouble();

        System.out.print("Input hour: ");
        int hours = sc.nextInt();

        System.out.print("Input minutes: ");
        int minutes = sc.nextInt();

        System.out.print("Input seconds: ");
        int seconds = sc.nextInt();

        // Convert everything to total seconds
        int hoursToSeconds = hours*3600;
        int minutesToSeconds = minutes*60;
        int totalSeconds = hoursToSeconds + minutesToSeconds + seconds;

        // Convert to m/s
        double mps = distance / totalSeconds;

        // Convert to km/h
        double kmh = (distance / 1000.0) / (totalSeconds / 3600.0);

        // Convert to mph (1 mile = 1609 meters)
        double mph = (distance / 1609.0) / (totalSeconds / 3600.0);

        System.out.println("\nYour speed in meters/second is " + mps);
        System.out.println("Your speed in km/h is " + kmh);
        System.out.println("Your speed in miles/h is " + mph);
    }
}

