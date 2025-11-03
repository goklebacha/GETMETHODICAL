import java.util.Scanner;

public class FavNumbers
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        System.out.println("=== Favorite Numbers Program ===");

        int favInt = SafeInput.getInt(in, "Enter your favorite Number");
        double favDouble = SafeInput.getDouble(in, "Enter your favorite decimal number");

        System.out.println("\nYour favorite integer is: " + favInt);
        System.out.println("Your favorite double is: " + favDouble);

        in.close();
    }
}