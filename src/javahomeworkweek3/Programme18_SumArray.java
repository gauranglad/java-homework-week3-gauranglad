package javahomeworkweek3;

/**
 * 18. Write a Java program to sum values of an array.
 */
public class Programme18_SumArray {
    public static void main(String[] args) {
        arraySum(); // call method
    }
    // declare method
    public static void arraySum() {
        int[] num = {45, 23, 65, 98, 78, 35, 12}; // declare array
        int sum = 0;
        for (int i = 0; i < num.length; i++) {
            sum += num[i];
        }
        System.out.println("Sum of the element of array is " + sum);
    }
}
