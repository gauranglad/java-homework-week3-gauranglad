package javahomeworkweek3;

import java.util.Scanner;

/**
 * 12. Write a program that tells us input value is number or an alphabet or symbol.
 */
public class Programme12_CheckValue {

    public static void main(String[] args) {
        //create scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the single character ");
        char ch = sc.next().charAt(0); //take input from user
        valueCheck(ch); // call method

    }
    // Method declare
    public static void valueCheck(char ch) {
        if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
            System.out.println("Enter value is character");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println("Enter value is number");
        } else {
            System.out.println("Enter value is symbol");
        }
    }
}
