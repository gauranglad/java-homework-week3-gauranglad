package javahomeworkweek3;

/**
 * 11. Write a java program to print the numbers between 1 to 100 which can be divided by 3
 * and 5 separately.
 */
public class Programme11_DivideByThreeFive {

    public static void main(String[] args) {
        numbers(); // call method
    }
    //method for print 1 to 100 and divide by 3 and 5
    public static void numbers() {
        int[] num3 = new int[100]; // initialization of array
        System.out.println("Number 1 to 100");
        for (int i = 0; i < 100; i++) {
            System.out.print(i + 1);
            num3[i] = i + 1;
            if (i < 99) {
                System.out.print(",");
            }
        }
        System.out.println("");
        System.out.println("Number divide by 3 are"); // logic for divide by 3
        for (int num : num3) {
            if (num % 3 == 0) {
                System.out.print(num);
                if (num < 99) {
                    System.out.print(",");
                }
            }
        }
        System.out.println("");
        System.out.println("Number divide by 5 are");// logic for divide by 5
        for (int num : num3) {
            if (num % 5 == 0) {
                System.out.print(num);
                if (num < 100) {
                    System.out.print(",");
                }
            }
        }
    }
}
