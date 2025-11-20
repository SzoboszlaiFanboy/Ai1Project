import java.util.Scanner;

/**
 * Write a description of class UserInput here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class UserInput
{
    public static void main(String[]args)
    {
       Scanner sc = new Scanner(System.in); //Scanner is a class which helps get input from user 
       System.out.println("Enter the firstNumber");
       int firstNumber = sc.nextInt(); //nextInt only takes Integer value from user while next gets String or name from user
       System.out.println("Enter the secondNumber");
       int secondNumber = sc.nextInt();
       int result = firstNumber + secondNumber;
       System.out.println("The sum of the numbers are: " +result);     
       
       int bigger = (firstNumber>secondNumber)?firstNumber:secondNumber; //conditional operator
       System.out.println("The bigger number is: " +bigger);
       
       
    }
}