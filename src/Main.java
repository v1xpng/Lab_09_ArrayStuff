import java.util.Random;
import java.util.Scanner;

import static java.lang.System.in;

public class Main {
    public static void main(String[] args) {
        Random rnd = new Random();
        Scanner in = new Scanner(System.in);
        int[] dataPoints = new int[100];

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }
        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));

        System.out.println();
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();

        int userValue = SafeInput.getRangedInt(in, "Enter a value between 1 and 100", 1, 100);
        System.out.println("You entered: " + userValue);
        System.out.println();

        int matchCount = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userValue) {
                matchCount++;
            }
        }
        System.out.println("The value " + userValue + " was found " + matchCount + " time(s) in the array!");
        System.out.println();

        int searchValue = SafeInput.getRangedInt(in, "Enter another value to search for (1-100)", 1, 100);
        boolean found = false;
        int foundIndex = -1;

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchValue) {
                found = true;
                foundIndex = i;
                break;
            }
        }
        if (found) {
            System.out.println("The value " + searchValue + " was found at array index " + foundIndex + "!");
        } else {
            System.out.println("The value " + searchValue + "was NOT found in the array.");
        }
        System.out.println();

        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum = sum + dataPoints[i];
        }

        System.out.println("The sum of the data set is " + sum + "!");
        System.out.println();

        int avg = 0;
        avg = sum / dataPoints.length;
        System.out.println("The average of the data set is " + avg + "!");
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
            System.out.println("The min value in the array is: " + min + "!");
            System.out.println("The max value in the array is: " + max + "!");
        }
    }

    public static double getAverage(int values[]) {
        int sum = 0;
        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }
        double average = (double) sum / values.length;
        return average;
    }
}