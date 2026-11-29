package Logical_Program;

import java.util.Scanner;

public class LeapYearCheck {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = scanner.nextInt();

        if (isLeapYear(year)) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }

        scanner.close();
    }

    public static boolean isLeapYear(int year) {
    	
    	if(year%400==0 || year%4==0 & year%100!=0) {
    		System.out.println(year+ " - Leap year");
    	}else {
    		System.out.println(year+" - Not Leap year");
    	}

        if (year % 400 == 0) {
            return true;
        }

        if (year % 100 == 0) {
            return false;
        }

        return year % 4 == 0;
    }
}