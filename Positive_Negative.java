//PROGRAM TO CHECK IF THE NUMBERS ARE POSITVE OR NEGATIVE
import java.util.*;
public class Positive_Negative
{
    public static void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n = 0 , i, s = 0, S = 0;
        for(i = 1 ; i <= 50 ; i++)
        { 
             System.out.println("ENTER AN INTEGER NUMBER");
            n = sc.nextInt();
            if(n >= 0)
            {
                System.out.println("POSITIVE");
                s = s + n;
            }
            else
            {
                System.out.println("NEGATIVE");
                S = S + n;
            }
        }    
    }
}