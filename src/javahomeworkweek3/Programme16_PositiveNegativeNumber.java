package javahomeworkweek3;

import java.util.Scanner;

/**
 * 16. Write the java program to check if enter number is “POSITIVE”, “NEGATIVE” or
 * “ZERO”
 */
public class Programme16_PositiveNegativeNumber {

    public static void main(String[] args) {
        checkNum(); // call method
    }

    // declare method
    public static void checkNum() {
        //create scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt(); // Take input from user
        if (num > 0) {
            System.out.println("Enter number " + num + " is POSITIVE number");
        } else if (num < 0) {
            System.out.println("Enter number " + num + " is NEGATIVE number");
        } else {
            System.out.println("Enter number is ZERO");
        }
        sc.close(); // scanner close
    }
}
