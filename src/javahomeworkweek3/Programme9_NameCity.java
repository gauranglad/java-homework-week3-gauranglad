package javahomeworkweek3;

import java.util.Scanner;

/**
 * 9. Same as above program-8 using switch statement.
 */
public class Programme9_NameCity {
    public static void main(String[] args) {
        //Create scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any alphabet between A to F");
        char ch = sc.next().toUpperCase().charAt(0);
        cityName(ch); //call method
        sc.close(); // scanner close
    }
    //method to find city base on alphabet
    public static void cityName(char ch) {
        switch (ch) {
            case 'A':
                System.out.println("City start with letter A is : Aberdeen");
                break;
            case 'B':
                System.out.println("City start with letter B is : Birmingham");
                break;
            case 'C':
                System.out.println("City start with letter C is : Cambridge");
                break;
            case 'D':
                System.out.println("City start with letter D is : Derby");
                break;
            case 'E':
                System.out.println("City start with letter E is : Edinburgh");
                break;
            case 'F':
                System.out.println("City start with letter F is : Falkirk");
                break;
            default:
                System.out.println("Please enter valid alphabet from A to Z ");
        }
    }
}
