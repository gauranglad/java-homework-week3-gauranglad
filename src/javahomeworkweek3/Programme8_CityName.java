package javahomeworkweek3;

import java.util.Scanner;

/**
 * 8. Input any alphabet from “A" to “F” and print their city name accordingly (use if else) if
 * any other alphabet should be invalid entry
 */
public class Programme8_CityName {

    public static void main(String[] args) {
        //create scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any alphabet between A to F");
        char ch = sc.next().toUpperCase().charAt(0);
        nameCity(ch); // call method
        sc.close(); // scanner close
    }
    // Method for find city name
    public static void nameCity(char ch) {
        if (ch == 'A') {
            System.out.println("City start with letter A is : Aberdeen");
        } else if (ch == 'B') {
            System.out.println("City start with letter B is : Birmingham");
        } else if (ch == 'C') {
            System.out.println("City start with letter C is : Cambridge");
        } else if (ch == 'D') {
            System.out.println("City start with letter D is : Derby");
        } else if (ch == 'E') {
            System.out.println("City start with letter E is : Edinburgh");
        } else if (ch == 'F') {
            System.out.println("City start with letter F is : Falkirk");
        } else {
            System.out.println("Please enter valid alphabet from A to Z ");
        }
    }
}
