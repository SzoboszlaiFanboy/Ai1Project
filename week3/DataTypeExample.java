package week3;


/**
 * Write a description of class DataTypeExample here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DataTypeExample
{
    public static void main(String[]args)
    {
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);
        System.out.println(Integer.BYTES);
        System.out.println(Integer.SIZE);
        System.out.println(Float.MAX_VALUE);
        System.out.println(Float.MIN_VALUE);
        System.out.println(Float.BYTES);
        System.out.println(Float.SIZE);
        
        byte b = 13;
        byte c = 14;
        byte d = (byte)(b+c);
        
        float f = 2.33f;
        
        long l = 233l; //small or capital L is allowed, long takes value as integer and since integer < long it(long) does not care
        
        int a = 10;
        float g = 2.333f;
        double k = 2.44;
        
        int x = (int)(a + g + k);
        System.out.println(x);
        
        int y = 10;
        int u = 4;
        float result = ((float)y/u);
        System.out.println(result);
        
        System.out.println("My Name is \nOozam"); 
        System.out.println("My Name is \n" + "\"Oozam\""); //To print "X"   
        
        int length = 10;
        int breadth = 20;
        int area = length * breadth;
        int perimeter = 2 * (length + breadth);
        System.out.println("The area of the rectangle is: " + area);
        System.out.println("The perimeter of the rectangle is: " + perimeter);
        
        int principle = 500;
        int year = 5;
        float rate = 2.3f;
        float interest = (float)((principle * year * rate)/100);
        System.out.println("The simple interest is: " + interest);
    }
}