package javahomeworkweek3;

import java.util.Scanner;

/**
 * 6. Write a java program to input any number and find out if it’s odd or even
 */
public class Programme6_EvenOdd {

    public static void main(String[] args) {
        //Create scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter number check whether it is even or odd");
        int num = sc.nextInt(); //Input from user
        oddEven(num); //call method
        sc.close(); //scanner close
    }
    //Method for check even/ odd number
    public static void oddEven(int num) {
        if (num % 2 == 0) {
            System.out.println("Enter number is even");
        } else {
            System.out.println("Enter number is odd");
        }
    }
}
