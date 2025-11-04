package javahomeworkweek3;

import java.util.Scanner;

/**
 * 20. Write a Java program to test if an array contains a specific value.
 */
public class Programme20_ArrayContain {

    public static void main(String[] args) {
        containArray(); // call method
    }
    // declare method
    public static void containArray() {
        //create scanner
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements");
        int n = sc.nextInt();// Take input from user

        int[] number = new int[n]; // declare array
        for (int i = 0; i < n; i++) {
            System.out.println("Enter element" + (i + 1) + " : ");
            number[i] = sc.nextInt();
        }
        System.out.println("Enter value to check it is element of array or not ");
        int x = sc.nextInt(); // take input from user
        boolean searchNum = false;

        for (int j : number) {
            if (j == x) {
                searchNum = true;
                break;
            }
        }
        if (searchNum) {
            System.out.println(x + " element is present in the array");
        } else {
            System.out.println(x + "element is not present in the array");
        }
        sc.close(); // scanner close
    }

}
