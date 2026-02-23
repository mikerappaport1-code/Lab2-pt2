import java.util.Scanner;

/**
 * Lab 2 Pt2 ProChall2
 * Reads first, middle, and last name, then prints the name and initials.
 *
 * @author Michael Rappaport
 * @version 1.0
 * @since Spring 2026
 */
public class ProChall2
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        String firstName, middleName, lastName;
        char firstInitial, middleInitial, lastInitial;

        System.out.print("Enter your first name: ");
        firstName = keyboard.nextLine();

        System.out.print("Enter your middle name: ");
        middleName = keyboard.nextLine();

        System.out.print("Enter your last name: ");
        lastName = keyboard.nextLine();

        firstInitial = firstName.charAt(0);
        middleInitial = middleName.charAt(0);
        lastInitial = lastName.charAt(0);

        System.out.println("My name is: " + firstName + " " + middleName + " " + lastName);
        System.out.println("My initials are: " + firstInitial + middleInitial + lastInitial);
    }
}