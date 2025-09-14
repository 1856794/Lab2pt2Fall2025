import java.util.Scanner;
/**
 * Will take a city name input through the scanner class. Using 
 * string methods it will return the number of characters in the
 * city, the city in all caps, the city in lower case, and
 * the first characterof the original string
 *
 * @author Robert Padilla
 * @version v1.0
 * @since 9/12/2025
 */
public class ProgChall12
{
    public static void main (String[] args){
        //int declaration
        String cityName, upperCase, lowerCase;
        int numberOfChars;
        char firstChar;
        
        //scanner object
        Scanner keyboard = new Scanner(System.in);
        
        //user prompt
        System.out.println("Enter a city: ");
        cityName = keyboard.nextLine();
        
        //int for length
        numberOfChars = cityName.length();
        
        //string for upper case
        upperCase = cityName.toUpperCase();
        
        //string for lower case
        lowerCase = cityName.toLowerCase();
        
        //first char
        firstChar = cityName.charAt(0);
        
        //display results
        
        System.out.println("The city entered has: " + numberOfChars +
                             " chars");
                             
        System.out.println("In upper case: " + upperCase);
        
        System.out.println("In lower case: " + lowerCase);
        
        System.out.println("First character: " + firstChar);
    }
}