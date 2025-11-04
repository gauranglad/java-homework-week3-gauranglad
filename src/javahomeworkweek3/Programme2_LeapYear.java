package javahomeworkweek3;

import java.util.Scanner;

/**
 * 2 Write a java program to input any year like (ex.2007) and find out if it is leap year or not?
 */
public class Programme2_LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //scanner object declare
        System.out.println("Enter year to check whether it is leap year or not ");
        int year = sc.nextInt(); // Take input from user
        yearLeap(year); // Method call
        sc.close(); // scanner close
    }
    // declare method
    public static void yearLeap(int year) {
        //Logic for find leap year
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println("Enter year " + year + " is leap year ");
        } else {
            System.out.println("Enter year " + year + " is not leap year ");
        }
    }
}
