import java.util.Scanner;

public class DevTest
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);


        String name = SafeInput.getNonZeroLenString(in, "Enter your name");
        System.out.println("You entered: " + name);



        int age = SafeInput.getInt(in, "Enter your age");
        System.out.println("You entered: " + age);



        System.out.println("\nTest 3: getDouble");
        double price = SafeInput.getDouble(in, "Enter a price");
        System.out.println("You entered: " + price);


        System.out.println("\nTest 4: getRangedInt");
        int month = SafeInput.getRangedInt(in, "Enter your birth month", 1, 12);
        System.out.println("You entered: " + month);


        System.out.println("\nTest 5: getRangedDouble");
        double percent = SafeInput.getRangedDouble(in, "Enter your grade percentage", 0.0, 100.0);
        System.out.println("You entered: " + percent);


        System.out.println("\nTest 6: getYNConfirm");
        boolean cont = SafeInput.getYNConfirm(in, "Do you want to continue?");
        System.out.println("Result (true = yes, false = no): " + cont);


        System.out.println("\nTest 7: getRegExString");
        String ssn = SafeInput.getRegExString(in, "Enter your SSN (xxx-xx-xxxx)", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("You entered valid SSN: " + ssn);


        System.out.println("\nTest 8: prettyHeader");
        SafeInput.prettyHeader("Testing Complete!");

        System.out.println("\n=== END OF TESTS ===");


        in.close();
    }
}