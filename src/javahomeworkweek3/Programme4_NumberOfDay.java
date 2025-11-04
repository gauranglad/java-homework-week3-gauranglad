package javahomeworkweek3;

import java.util.Scanner;

/**
 * 4 Number of Days In Month
 * Write a method isLeapYear with a parameter of type int named year. The parameter needs to be greater than or equal to 1 and less than or equal to 9999. If the parameter is not in that range return false. Otherwise, if it is in the valid range, calculate if the year is a leap year and return true if it is, otherwise return false. A year is a leap year if it is divisible by 4 but not by 100, or it is divisible by 400. Example of input/Output:
 * isLeapYear(-1600); should return false since the parameter is not in the range(1-9999)
 * isLeapYear(1600); should return true since 1600 is a leap year
 * isLeapYear(2017); should return false since 2017 is not a leap year
 * isLeapYear(2000);should return true because 2000 is a leap year
 * Write another method getDaysInMonth with two parameter month and year. Both of type int. If parameter month is < 1 or >12 return -1. If parameter year is <1 or >9999 than return -1. This method needs to return the number of days in the month. Be careful about leap years they have 29 days in month 2 (February). You should check if the year is a leap year using the method isLeapYear describe above.
 * Example of input/Output:
 * getDaysInMonth(1, 2020); should return 31 since January has 31 days.
 * getDaysInMonth(2, 2020); should return 29 since February has 29 days in a year and 2020 is a leap
 * year.
 * getDaysInMonth(2, 2018); should return 28 since February has 28 days if it’s not a leap year and
 * 2018 is not a leap year.
 * getDaysInMonth(-1, 2020); should return -1 since the parameter month is invalid.
 * getDaysInMonth(1, -2020); should return -1 since the parameter year is outside the range of 1 to
 * 9999
 */
public class Programme4_NumberOfDay {

    public static void main(String[] args) {
        //Declare scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a year between 1-9999");
        int year = sc.nextInt(); //Take input from user
        //Check enter year leap or not
        boolean leap = isLeapYear(year);
        if (leap) {
            System.out.println(year + " is a Leap Year ");
        } else {
            System.out.println(year + " is not a Leap Year");
        }
        System.out.println("Enter a year between 1-12");
        //get month input
        int month = sc.nextInt();
        //get days in months
        int days = getDaysInMonth(month, year);
        if (days == -1) {
            System.out.println("Invalid month or year");
        } else if (leap && days != -1) {
            System.out.println("Month " + month + " of year " + year + " has " + days + " days"
                    + " and " + year + " is leap year ");
        } else {
            System.out.println("Month " + month + " of year " + year + " has " + days + " days."
                    + " and " + year + " is not leap year ");
        }
        sc.close();// close scanner
    }

    //Method for check enter year is leap or not
    public static boolean isLeapYear(int year) {
        if (year >= 1 && year <= 9999) {
            if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                return true;
            }
        }
        return false;
    }

    //Method to get number of days in the month
    public static int getDaysInMonth(int month, int year) {
        int days;
        if (month < 1 || month > 12 || year < 1 || year > 9999) {
            return -1;
        }
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                days = 31;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                days = 30;
                break;
            case 2: //condition for February month's days
                if (isLeapYear(year)) {
                    days = 29;
                } else {
                    days = 28;
                }
                break;
            default:
                days = -1;
        }
        return days;
    }
}
