import java.util.Scanner; // Scanner class
/**
 * Will ask a user for their first, middle, and last name using the 
 * scanner class. String methods will be used to get the first letter
 * of each name and assign them to char variables.
 *
 * @author Robert Padilla
 * @version v1.0
 * @since 9/12/2025
 */
public class ProgChall2
{
   public static void main (String[] args){
       
       //variable declarations
       
       String firstName, middleName, lastName;
       char firstInit, middleInit, lastInit;
       
       //create scanner object
       
       Scanner keyboard = new Scanner(System.in);
       
       //user prompt for first name
       
       System.out.println("Enter your first name: ");
       
       //user response
       
       firstName = keyboard.nextLine();
       
       //user prompt for middle name
       
       System.out.println("Enter your middle name: ");
       
       //user response
       
       middleName = keyboard.nextLine();
       
       //user prompt for last name
       
       System.out.println("Enter your last name: ");
       
       //user response
       
       lastName = keyboard.nextLine();
       
       //using string methods to extract initials
       
       firstInit = firstName.charAt(0);
       middleInit = middleName.charAt(0);
       lastInit = lastName.charAt(0);
       
       //display results
       
       System.out.println("Your name is: " + firstName + " " + 
                           middleName + " " + lastName);
       System.out.println("Your initials are: " + firstInit + 
                           middleInit + lastInit);
                          
   }
}