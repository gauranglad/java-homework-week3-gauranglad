package javahomeworkweek3;

import java.util.Scanner;

/**
 * 13. Write a Java program which input any number between 1 to 7 and it print The Days name MONDAY, TUESDAY…..SUNDAY of the week accordingly by using switch.
 * NOTE: if number is out of selection Print message “Week contains 1 to 7 days”
 */

public class Programme13_DaysBy {
    public static void main(String[] args) {
        days(); // call method
    }
    // method declaration
    public static void days() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number (1-7) to check day of the week ");
        int num = sc.nextInt();
        switch (num) {
            case 1:
                System.out.println("It is Monday");
                break;
            case 2:
                System.out.println("It is Tuesday");
                break;
            case 3:
                System.out.println("It is Wednesday");
                break;
            case 4:
                System.out.println("It is Thursday");
                break;
            case 5:
                System.out.println("It is Friday");
                break;
            case 6:
                System.out.println("It is Saturday");
                break;
            case 7:
                System.out.println("It is Sunday");
                break;
            default:
                System.out.println("Week contain 1 to 7 days");
        }
    }
}
