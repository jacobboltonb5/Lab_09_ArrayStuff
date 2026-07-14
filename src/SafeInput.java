import java.util.Scanner;

public class SafeInput
{
    /**
     * Gets an int value within a specified inclusive range from the user.
     *
     * @param pipe   Scanner instance to read the input
     * @param prompt prompt message to tell the user what to input
     * @param low    low end of the inclusive range
     * @param high   high end of the inclusive range
     * @return an int value within the inclusive range [low, high]
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retVal = 0;
        boolean done = false;
        String trash = "";

        do
        {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear the buffer
                if (retVal >= low && retVal <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("Number is out of range [" + low + " - " + high + "]: " + retVal);
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter an int: " + trash);
            }
        } while (!done);

        return retVal;
    }
}