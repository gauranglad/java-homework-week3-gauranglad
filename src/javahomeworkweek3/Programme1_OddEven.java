package javahomeworkweek3;

import java.util.Scanner;

/**
 * 1. Write a java program that tells us that Input number is odd or even?
 */
public class Programme1_OddEven {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //scanner object declare
        System.out.println("Enter number to check whether it is even or odd ");
        int num = sc.nextInt(); // Take input from user
        evenOdd(num); //method call
        sc.close(); // scanner close
    }

    //create method check even or odd number
    public static void evenOdd(int number) {
        //Output
        System.out.println("Enter number " + number + " is " + (number % 2 == 0 ? "Even" : "Odd"));
    }
}
