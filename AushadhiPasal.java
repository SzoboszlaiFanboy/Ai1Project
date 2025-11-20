import java.util.Scanner;

/**
 * Write a description of class AushadhiPasal here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AushadhiPasal
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter medicine name You want to purchase: ");
        String MedicineName = sc.next();
        System.out.println("Enter quantity of Medicine you need: ");
        int Quantity = sc.nextInt();
        int NumberOfMedicine = 20;
        int Cost = 100 * Quantity;
        int RemainingStock = NumberOfMedicine - Quantity;
        String Yes = ("Medicine Available and Your total cost is: " + Cost +  "The Remaining Stock is: " + RemainingStock);
        String No = ("Medicine Not Available");
        String Result = (Quantity > NumberOfMedicine)?No:Yes;
        System.out.println(Result);
    }
}