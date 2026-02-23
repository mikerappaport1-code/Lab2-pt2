import java.util.Scanner;

/**
 * Lab 2 Pt2 ProChall12
 * Reads a city name and prints character count, uppercase, lowercase, and first character.
 *
 * @author Michael Rappaport
 * @version 1.0
 * @since Spring 2026
 */
public class ProChall12
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        String city;
        int numChars;
        String upper, lower;
        char firstChar;

        System.out.print("Enter a city: ");
        city = keyboard.nextLine();

        numChars = city.length();
        upper = city.toUpperCase();
        lower = city.toLowerCase();
        firstChar = city.charAt(0);

        System.out.println("The city entered has: " + numChars + " chars");
        System.out.println("In upper case: " + upper);
        System.out.println("In lower case: " + lower);
        System.out.println("First character: " + firstChar);
    }
}