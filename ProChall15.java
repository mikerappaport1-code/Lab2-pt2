import java.util.Scanner;

/**
 * Lab 2 Pt2 ProChall15
 * Calculates the cost of buying stock, the commission, and the total paid.
 *
 * @author Michael Rappaport
 * @version 1.0
 * @since Spring 2026
 */
public class ProChall15
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        final double COMM_RATE = 0.02;

        int shares;
        double pricePerShare;
        double stockCost;
        double commission;
        double totalPaid;

        System.out.print("Enter the number of shares: ");
        shares = keyboard.nextInt();

        System.out.print("Enter the price per share: ");
        pricePerShare = keyboard.nextDouble();

        stockCost = shares * pricePerShare;
        commission = stockCost * COMM_RATE;
        totalPaid = stockCost + commission;

        System.out.printf("Stock cost: $%.2f%n", stockCost);
        System.out.printf("Commission: $%.2f%n", commission);
        System.out.printf("Total paid: $%.2f%n", totalPaid);
    }
}