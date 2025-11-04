package javahomeworkweek3;

/**
 * 19. Write a Java program to calculate the average value of array elements.
 */
public class Programme19_AverageOfArray {
    public static void main(String[] args) {
        arrayAvg();// call method
    }
    // declare method
    public static void arrayAvg() {
        int[] num = {45, 23, 65, 98, 78, 35, 12,80,98};// declare array
        int sum = 0;
        for (int i = 0; i < num.length; i++) {
            sum += num[i];
        }
        System.out.println("Sum of the element of array is " + (sum / num.length));
    }
}
