import java.util.Random;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        // ===== Part 1 =====

        // Step 1: Declare an int array named dataPoints with a length of 100
        int[] dataPoints = new int[100];

        // Step 2: Fill dataPoints with random values from 1 to 100
        for (int i = 0; i < dataPoints.length; i++)
        {
            dataPoints[i] = rnd.nextInt(100) + 1; // 1 - 100 inclusive
        }

        // Step 3: Display all values on one line separated by " | "
        System.out.println("The dataPoints array contains:");
        for (int i = 0; i < dataPoints.length; i++)
        {
            System.out.print(dataPoints[i] + " | ");
        }
        System.out.println(); // move to the next line when done

        // Step 4: Calculate and display the sum and average of dataPoints
        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++)
        {
            sum += dataPoints[i];
        }
        double average = (double) sum / dataPoints.length;

        System.out.println("The sum of the random array dataPoints is: " + sum);
        System.out.printf("The average of the random array dataPoints is: %.2f%n", average);

        // ===== Part 2: Linear scan (search) =====

        // Step 5: Get a value from 1 - 100 from the user with SafeInput
        int target = SafeInput.getRangedInt(in, "Enter a value to count within the array", 1, 100);

        // Step 6: Count how many times the user's value appears in dataPoints
        int count = 0;
        for (int i = 0; i < dataPoints.length; i++)
        {
            if (dataPoints[i] == target)
            {
                count++;
            }
        }
        System.out.println("The value " + target + " was found " + count + " time(s) within the dataPoints array.");

        // Step 7: Find the FIRST position of a user value, short circuit with break
        int searchVal = SafeInput.getRangedInt(in, "Enter a value to search for within the array", 1, 100);
        boolean found = false;
        int position = -1;

        for (int i = 0; i < dataPoints.length; i++)
        {
            if (dataPoints[i] == searchVal)
            {
                found = true;
                position = i;
                break; // short circuit: stop at the first match
            }
        }

        if (found)
        {
            System.out.println("The value " + searchVal + " was found at array index " + position + ".");
        }
        else
        {
            System.out.println("The value " + searchVal + " was not found within the dataPoints array.");
        }

        // Step 8: Scan for the minimum and maximum values in dataPoints
        int min = dataPoints[0];
        int max = dataPoints[0];

        for (int i = 1; i < dataPoints.length; i++)
        {
            if (dataPoints[i] < min)
            {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max)
            {
                max = dataPoints[i];
            }
        }
        System.out.println("The minimum value in the dataPoints array is: " + min);
        System.out.println("The maximum value in the dataPoints array is: " + max);

        // Step 9: Test the static getAverage(double[]) method.
        // getAverage takes a double[] but dataPoints is an int[], so we
        // copy the int values into a double array before calling it.
        double[] dataPointsDouble = new double[dataPoints.length];
        for (int i = 0; i < dataPoints.length; i++)
        {
            dataPointsDouble[i] = dataPoints[i];
        }

        System.out.println("Average of dataPoints is: " + getAverage(dataPointsDouble));
    }

    // Step 9: static method goes immediately after main
    /**
     * Returns the average of an array of double values.
     *
     * @param values a filled array of doubles
     * @return the average of the values in the array
     */
    public static double getAverage(double[] values)
    {
        double sum = 0;
        for (int i = 0; i < values.length; i++)
        {
            sum += values[i];
        }
        return sum / values.length;
    }
}