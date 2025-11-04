package javahomeworkweek3;

import java.util.Scanner;

/**
 *5  WAP to input employee id, name, basic salary then find HRA, TA, DA, PF and Gross salary
 * HRA = basic salary 10%
 * DA = Basic salary 8%
 * TA = Basic salary 9%
 * PF= Basic salary 20%
 * Gross salary = basic salary + HRA + TA + DA –PF
 * Print in following format
 */
public class Programme5_Salary {

    public static void main(String[] args) {
        //Declare scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee ID ");
        int empID = sc.nextInt(); // Input from user
        sc.nextLine();
        System.out.println("Enter Employee Name ");
        String empName = sc.nextLine();// Input from user
        System.out.println("Enter Employee basic salary ");
        double empSalary = sc.nextDouble();// Input from user
        salarySlip(empID,empName,empSalary); // Call method
        sc.close(); //scanner close
    }

    //Method for calculate salary and print payslip
    public static void salarySlip(int empID, String name, double empSalary) {
        double hra = (empSalary * 10) / 100;
        double ta = (empSalary * 8) / 100;
        double da = (empSalary * 9) / 100;
        double pf = (empSalary * 20) / 100;
        double grossSalary = empSalary + hra + ta + da - pf;
        //Print payslip
        System.out.println(" _______________________________ ");
        System.out.println("|          Salary Slip          |");
        System.out.println("|_______________________________|");
        System.out.println("| Employee Id   : " + empID + "            |");
        System.out.println("| Employee Name : " + name + "       |");
        System.out.println("|_______________________________|");
        System.out.println("| Basic Salary  : " + empSalary + "      |");
        System.out.println("| HRA 10%       : " + hra + "       |");
        System.out.println("| TA 9%         : " + ta + "       |");
        System.out.println("| DA 8%         : " + da + "       |");
        System.out.println("| PF -20%       : " + pf + "       |");
        System.out.println("|______________________________|");
        System.out.println("| Gross Salary  : " + grossSalary + "      |");
        System.out.println("|===============================|");
    }
}
