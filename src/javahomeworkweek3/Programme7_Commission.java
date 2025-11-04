package javahomeworkweek3;

import java.util.Scanner;

/**
 * 7. Write a java program input sales id, seller's name, sales amount, and salary basic and then fined this sales
 * Commission
 * Sales amount >= 50,000 35%
 * Sales amount >= 30,000 20%
 * >= 20,000 10%
 * >= 10,000 5%
 * < 10,000 2%
 */
public class Programme7_Commission {
    public static void main(String[] args) {
        //create scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter sales ID");
        int salesID = sc.nextInt(); // Take input from user
        sc.nextLine();
        System.out.println("Enter seller's name");
        String salerName = sc.nextLine();// Take input from user
        System.out.println("Enter sales amount");
        double salesAmount = sc.nextDouble();// Take input from user
        System.out.println("Enter basic salary");
        double basicSalary = sc.nextDouble();// Take input from user
        salesData(salesID, salerName, salesAmount, basicSalary); //call method
        sc.close(); // scanner close
    }
    //method for calculation commission
    public static void salesData(int salesID, String salerName, double salesAmount, double basicSalary) {
        double commission = 0;
        if (salesAmount >= 50000) {
            commission = (salesAmount * 35) / 100;
        } else if (salesAmount >= 30000) {
            commission = (salesAmount * 20) / 100;
        } else if (salesAmount >= 20000) {
            commission = (salesAmount * 10) / 100;
        } else if (salesAmount >= 10000) {
            commission = (salesAmount * 5) / 100;
        } else {
            commission = (salesAmount * 2) / 100;
        }
        //print commission report
        System.out.println("------ Sales Commission Report ------");
        System.out.println("Sales ID      : " + salesID);
        System.out.println("Seller Name   : " + salerName);
        System.out.println("Basic Salary  : £" + basicSalary);
        System.out.println("Sales Amount  : £" + salesAmount);
        System.out.println("Commission    : £" + commission);
        System.out.println("------------------------------------");
    }
}
