

//Write a program to accept 3 sides of a triangle. Check and display if the sides are Pythagorean triplets or not
import java.util.*;
public class Pythagoras_theorem
{
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("ENTER 3 NUMBERS");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        if (a + b > c && b + c > a && c + a > b)
        {
            if(a == b && b == c )
                 System.out.println("THESE SIDES MAKE AN EQUILATERAL TRIANGLE...THEY ARENT PYTHAGOREAN TRIPLETS");
            else
            {
                 if (a > b && a > c)
                 {
                     if (Math.sqrt(a*a) == Math.sqrt(b*b + c*c))
                         System.out.println("THESE ARE PYTHAGOREAN TRIPLETS");
                     else
                         System.out.println("THESE ARENT PYTHAGOREAN TRIPLETS");
                 }
                 if (b > a && b > c)
                 {
                     if (Math.sqrt(b*b) == Math.sqrt(a*a + c*c))
                         System.out.println("THESE ARE PYTHAGOREAN TRIPLETS");
                     else
                         System.out.println("THESE ARENT PYTHAGOREAN TRIPLETS");
                 }
                 if (c > b && c > a)
                 {
                     if (Math.sqrt(c*c) == Math.sqrt(b*b + a*a))
                         System.out.println("THESE ARE PYTHAGOREAN TRIPLETS");
                     else
                         System.out.println("THESE ARENT PYTHAGOREAN TRIPLETS");
                 }
            }    
        }
        else
            System.out.println("THESE NUMBERS DON'T MAKE A TRIANGLE");
    }
}    