import java.util.Random;

public class Task2 {
    public static void main(String[] args) {

        Random rand = new Random();
        int[] dataPoints = new int[100];

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
        }

        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i] + " ");

            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }
    }
}