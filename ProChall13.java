import java.util.Scanner;

/**
 * Lab 2 Pt2 ProChall13
 * Prompts user for a meal amount and calculates tax, tip, and total.
 *
 * @author Michael Rappaport
 * @version 1.0
 * @since Spring 2026
 */
public class ProChall13
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        final double TAX_RATE = 0.0675;
        final double TIP_RATE = 0.20;

        double mealAmount;
        double taxAmount;
        double tipAmount;
        double totalBill;

        System.out.print("Enter meal amount: $");
        mealAmount = keyboard.nextDouble();

        taxAmount = mealAmount * TAX_RATE;
        tipAmount = mealAmount * TIP_RATE;
        totalBill = mealAmount + taxAmount + tipAmount;

        System.out.printf("The tax is: $%.2f%n", taxAmount);
        System.out.printf("The tip is: $%.2f%n", tipAmount);
        System.out.printf("The meal cost with tax and tip is: $%.2f%n", totalBill);
    }
}