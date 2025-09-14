import java.util.Scanner; //scanner class
/**
 * User enters meal amount using scanner object and calculates 
 * tax and tip. Prints out a final statement with final cost
 * after tax and tip
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ProgChall13
{
    public static void main (String[] args){
        //varaible declaration
        double initialPrice, afterTaxTipPrice, taxAmount, tipAmount;
        
        final double taxRate = .0675;
        final double tipRate = .2;
        
        //scanner object
        
        Scanner keyboard = new Scanner(System.in);
        
        //user prompt and input
        
        System.out.println("Enter meal amount: ");
        initialPrice = keyboard.nextDouble();
        
        //operations
        taxAmount = initialPrice * taxRate;
        tipAmount = initialPrice *tipRate;
        afterTaxTipPrice = initialPrice + taxAmount + tipAmount;
        
        //display results
        System.out.print("The tax is : ");
        System.out.printf("$%, .2f", taxAmount);
        System.out.print("\nThe tip is: ");
        System.out.printf("$%, .2f", tipAmount);
        System.out.printf("\nThe meal cost with tax and tip is: ");
        System.out.printf("$%, .2f", afterTaxTipPrice);
        
    }
}