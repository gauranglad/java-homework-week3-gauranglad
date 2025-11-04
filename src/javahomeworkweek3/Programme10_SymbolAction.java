package javahomeworkweek3;

import java.util.Scanner;

/**
 * 10. Write a java program to input any two number and ask user to enter their symbol (+, -,
 * /, *) find addition, Subtraction, multiplication and division according to their symbol
 * (using if else)
 */
public class Programme10_SymbolAction {

    public static void main(String[] args) {
        //create scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number");
        double num1 = sc.nextDouble(); // take input from user
        System.out.println("Enter second number");
        double num2 = sc.nextDouble(); //take input from user
        System.out.println("Enter any one symbol from (+,-,*,/) for perform calculation");
        char ch = sc.next().charAt(0);
        actSymbol(ch, num1, num2); // call method
        sc.close(); //scanner close
    }
    // method for calculation based on symbol
    public static void actSymbol(char ch, double num1, double num2) {
        if (ch == '+') {
            System.out.println("Addition of two number is " + (num1 + num2));
        } else if (ch == '-') {
            System.out.println("Subtraction of two number is " + (num1 - num2));
        } else if (ch == '*') {
            System.out.println("Multiplication of two number is " + (num1 * num2));
        } else if (ch == '/') {
            System.out.println("Division of two number is " + (num1 / num2));
        } else {
            System.out.println("Please select valid symbol from (+,-,*,/) to perform calculation ");
        }
    }
}
