import java.util.Scanner;

public class Reggie
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        System.out.println("=== RegEx is Magic ===");

        String ssn = SafeInput.getRegExString(in, "Enter SSN (###-##-####)", "^\\d{3}-\\d{2}-\\d{4}$");
        String mNum = SafeInput.getRegExString(in, "Enter UC M number (M#####)", "^(M|m)\\d{5}$");
        String menu = SafeInput.getRegExString(in, "Enter menu choice [O/S/V/Q]", "^[OoSsVvQq]$");

        System.out.println("\nSSN: " + ssn);
        System.out.println("M number: " + mNum.toUpperCase());
        System.out.println("Menu choice: " + menu.toUpperCase());

        in.close();
    }
}