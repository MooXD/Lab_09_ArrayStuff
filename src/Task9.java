import java.util.Random;
import java.util.Scanner;

public class Task9 {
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

        System.out.println("The sum of the random array dataPoints is: " + sum);
        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));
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
        System.out.println();

        System.out.print("Enter another value to find (between 1 and 100): ");
        int userValue2 = in.nextInt();

        int foundIndex = -1;

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userValue2) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex != -1) {
            System.out.println("The value " + userValue2 + " was found at array index " + foundIndex);
        } else {
            System.out.println("The value " + userValue2 + " was not found in the array.");
        }
        System.out.println();

        int min = dataPoints[0];
        int max = dataPoints[0];

        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }

        System.out.println("The minimum value in the array is: " + min);
        System.out.println("The maximum value in the array is: " + max);
    }

    public static double getAverage(int values[])
    {
        int sum = 0;
        for (int i = 0; i < values.length; i++) {
            sum = sum + values[i];
        }

        return (double) sum / values.length;
    }
}