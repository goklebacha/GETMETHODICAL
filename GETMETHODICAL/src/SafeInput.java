import java.util.Scanner;

public class SafeInput
{

    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString;
        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.trim().isEmpty());
        return retString;
    }


    public static int getInt(Scanner pipe, String prompt)
    {
        int retVal = 0;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                valid = true;
            }
            else
            {
                System.out.println("Invalid input. Please enter an integer.");
            }
            pipe.nextLine();
        } while (!valid);
        return retVal;
    }


    public static double getDouble(Scanner pipe, String prompt)
    {
        double retVal = 0;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                valid = true;
            }
            else
            {
                System.out.println("Invalid input. Please enter a number.");
            }
            pipe.nextLine();
        } while (!valid);
        return retVal;
    }


    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retVal = 0;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                if (retVal >= low && retVal <= high)
                {
                    valid = true;
                }
                else
                {
                    System.out.println("Input out of range. Try again.");
                }
            }
            else
            {
                System.out.println("Invalid input. Please enter an integer.");
            }
            pipe.nextLine();
        } while (!valid);
        return retVal;
    }

    // 5. Get a ranged double
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retVal = 0;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                if (retVal >= low && retVal <= high)
                {
                    valid = true;
                }
                else
                {
                    System.out.println("Input out of range. Try again.");
                }
            }
            else
            {
                System.out.println("Invalid input. Please enter a number.");
            }
            pipe.nextLine();
        } while (!valid);
        return retVal;
    }


    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        boolean result = false;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            String response = pipe.nextLine().trim();
            if (response.equalsIgnoreCase("Y"))
            {
                result = true;
                valid = true;
            }
            else if (response.equalsIgnoreCase("N"))
            {
                valid = true;
            }
            else
            {
                System.out.println("Please enter Y or N.");
            }
        } while (!valid);
        return result;
    }


    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String response;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();
            if (response.matches(regEx))
            {
                valid = true;
            }
            else
            {
                System.out.println("Input does not match required pattern.");
            }
        } while (!valid);
        return response;
    }


    public static void prettyHeader(String msg)
    {
        final int WIDTH = 60;
        final int EDGE_STARS = 3;


        for (int i = 0; i < WIDTH; i++)
            System.out.print("*");
        System.out.println();


        int spaceForMsg = WIDTH - (EDGE_STARS * 2);
        int leftPadding = (spaceForMsg - msg.length()) / 2;
        int rightPadding = spaceForMsg - msg.length() - leftPadding;

        for (int i = 0; i < EDGE_STARS; i++)
            System.out.print("*");
        for (int i = 0; i < leftPadding; i++)
            System.out.print(" ");
        System.out.print(msg);
        for (int i = 0; i < rightPadding; i++)
            System.out.print(" ");
        for (int i = 0; i < EDGE_STARS; i++)
            System.out.print("*");
        System.out.println();


        for (int i = 0; i < WIDTH; i++)
            System.out.print("*");
        System.out.println();
    }
}