package javahomeworkweek3;

import java.util.Scanner;

/**
 *3 Write a java program to input student Name, roll No, and three subjects Math, Science and
 * English marks (marks is between 0 to 100 and if it is out of range print error message “Invalid
 * Input, Marks should between 0 to 100”) and find out total, percentage and result.
 * If he is pass or fail on basis of percentage (pass>=35) and also give them grade if %> = 80 A+,
 * %> = 60 A, %> = 50 B, %> = 35 C And print Mark Sheet
 */
public class Programme3_Marksheet {

    public static void main(String[] args) {
        //declare scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student name:");
        String name = sc.nextLine(); //Input from user
        System.out.println("Enter student roll number:");
        int rollNum = sc.nextInt();//Input from user
        System.out.println("Enter Maths subject mark:");
        double mathsMark = sc.nextInt();//Input from user
        System.out.println("Enter Science subject mark:");
        double scienceMark = sc.nextInt();//Input from user
        System.out.println("Enter English subject mark:");
        double englishMark = sc.nextInt();//Input from user
        //call total method and store total value
        double total = total(mathsMark, scienceMark, englishMark);
        //call percentage method and store percentage value
        double percentage = percentage(mathsMark, scienceMark, englishMark);
        // call grade method for result and grade
        String[] resultData = grade(percentage);
        // Method for display marksheet
        displayResult(name, rollNum, mathsMark, scienceMark, englishMark, total, percentage, resultData);
        sc.close(); // close scanner
    }

    //Total mark calculation method
    public static double total(double mathsMark, double scienceMark, double englishMark) {
        if ((mathsMark < 0 || mathsMark > 100) || (scienceMark < 0 || scienceMark > 100) || (englishMark < 0 || englishMark > 100)) {
            System.out.println("Please enter marks between range 0 to 100");
            System.exit(0);
        }
        return (mathsMark + scienceMark + englishMark);
    }

    //Total mark percentage method
    public static double percentage(double mathsMark, double scienceMark, double englishMark) {
        return (mathsMark + scienceMark + englishMark) / 3;
    }

    //Result and grade method
    public static String[] grade(double percentage) {
        String[] data = new String[2];
        if (percentage >= 35) {
            data[0] = "Pass";
            if (percentage >= 80 && percentage <= 100) {
                data[1] = "A+";
            } else if (percentage >= 60 && percentage < 80) {
                data[1] = "A";
            } else if (percentage >= 50 && percentage < 35) {
                data[1] = "B";
            } else data[1] = "C";
        } else {
            data[0] = "Fail";
            data[1] = "-";
        }
        return data;
    }

    //Display marksheet method
    public static void displayResult(String name, int rollNumber, double mathsMark, double scienceMark, double englishMark, double total, double percentage, String[] data) {
        System.out.println("-----------------------------------------");
        System.out.println("|               Mark Sheet              |");
        System.out.println("-----------------------------------------");
        System.out.println("| Name            : " + name);
        System.out.println("| Roll No         : " + rollNumber);
        System.out.println("-----------------------------------------");
        System.out.println("| Subjects        : Marks               |");
        System.out.println("-----------------------------------------");
        System.out.println("| Math            : " + mathsMark);
        System.out.println("| Science         : " + scienceMark);
        System.out.println("| English         : " + englishMark);
        System.out.println("-----------------------------------------");
        System.out.println("| Total           : " + total);
        System.out.println("-----------------------------------------");
        System.out.println("| Percentage      : " + (String.format("%.2f", percentage)));
        System.out.println("| Result          : " + data[0]);
        System.out.println("| Grade           : " + data[1]);
        System.out.println("-----------------------------------------");
    }
}
