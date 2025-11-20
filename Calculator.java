import java.util.Scanner;

/**
 * Write a description of class Calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Calculator
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input the firstNumber: ");
        int firstNumber = sc.nextInt();
        System.out.println("Inpute secondNumber: ");
        int secondNumber = sc.nextInt();
        int Sum = firstNumber + secondNumber;
        int Subtraction = firstNumber - secondNumber;
        int Multiplication = firstNumber * secondNumber;
        System.out.println("The Sum of the numbers are: " +Sum);
        System.out.println("The subtraction of the numbers are: " +Subtraction);   
        System.out.println("The Multiplication of the numbers are: " +Multiplication);     
    }
}