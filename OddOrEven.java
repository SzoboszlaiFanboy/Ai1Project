import java.util.Scanner;

/**
 * Write a description of class OddOrEven here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OddOrEven
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number: ");
        int Number = sc.nextInt();
        String Odd = ("The Number Is Odd");
        String Even = ("The Number is Even");
        String Output = (Number%2==0)?Even:Odd;
        System.out.println(Output);
    }
}