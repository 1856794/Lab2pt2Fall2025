import java.util.Scanner;
/**
 * Asks user for price per share and the number of the shares purchased.
 * prints out the total cost of shares, commission cost, then
 * the adjusted total cost
 *
 * @author Robert Padilla
 * @version v1.0
 * @since 9/13/2025
 */
public class ProgChall15
{
    public static void main (String[] args){
        //variables
        int shares;
        double pricePerShare, totalShareCost, commissionCost, totalCost;
        final double commissionRate = .02;
        
        //user prompt and scanner
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter number of shares purchased: ");
        shares = keyboard.nextInt();
        
        System.out.println("Enter price per share: ");
        pricePerShare = keyboard.nextDouble();
        
        //operations
        totalShareCost = shares * pricePerShare;
        commissionCost = totalShareCost * commissionRate;
        totalCost = totalShareCost + commissionCost;
        
        //results
        System.out.println("Total cost of shares are: $" + totalShareCost);
        System.out.println("Commission Cost is: $" + commissionCost);
        System.out.println("Total Cost is : $" + totalCost);
        
        
        
    }
    
}