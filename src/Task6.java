import java.util.Random;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {

        Random rand = new Random();
        Scanner in = new Scanner(System.in);
        int[] dataPoints = new int[100];

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
        }

        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);

            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();
        System.out.println();

        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum = sum + dataPoints[i];
        }

        double average = (double) sum / dataPoints.length;

        System.out.println("The sum of the random array dataPoints is: " + sum);
        System.out.println("The average of the random array dataPoints is: " + average);
        System.out.println();

        System.out.print("Enter a value to search for (between 1 and 100): ");
        int userValue = in.nextInt();

        int count = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userValue) {
                count = count + 1;
            }
        }

        System.out.println("The value " + userValue + " was found " + count + " times in the array.");
    }
}