package javahomeworkweek3;

import java.util.Arrays;

/**
 * 17. Write a Java program to sort a numeric array and a string array.
 */
public class Programme17_SortArray {
    public static void main(String[] args) {
        arraySor(); // method call
    }
// declare method
    public static void arraySor() {
        int[] num = {45, 23, 65, 98, 78, 35, 12};// declare numeric array
        String[] name = {"India", "Australia", "New Zealand", "United Kingdom", "United Arab Emirates"};// declare string array

        System.out.println("Before short numeric array is ");
        System.out.println(Arrays.toString(num));
        Arrays.sort(num); //sort numeric array
        System.out.println("After short numeric array is ");
        System.out.println(Arrays.toString(num));
        System.out.println("Before short alphabetic array is ");
        System.out.println(Arrays.toString(name));
        Arrays.sort(name);//sort string array
        System.out.println("After short alphabetic array is ");
        System.out.println(Arrays.toString(name));
    }
}

