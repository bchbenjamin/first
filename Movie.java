import java.util.*;
public class Movie
{
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("ENTER MOVIE NAME");
        String mn = sc.nextLine();
        System.out.println("ENTER RATING");
        double r = sc.nextDouble();
        if (r>=0.0&&r<=2.0)
           System.out.println("FLOP");
        if (r>2.0&&r<3.5)
           System.out.println("SEMI-HIT");
        if (r>=3.5&&r<=4.5)
           System.out.println("HIT");
        if (r>=4.6&&r<=5.0)
           System.out.println("SUPER-HIT");  
    }
}        
           