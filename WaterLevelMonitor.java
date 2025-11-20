
/**
 * Write a description of class WaterLevelMonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaterLevelMonitor
{
    public static void main(String[]args)
    {
        int Waterlevel1 = 950;
        int Waterlevel2 = 1000;
        int Waterlevel3 = 1200;
        System.out.println("The current water level is:" +Waterlevel1 );
        String Warning = ("WARNING: Water level has reached 1000L or more!");
        String Safe = ("Status: Normal");
        String level = (Waterlevel1 >= 1000)?Warning:Safe;
        System.out.println(level);
    }
}