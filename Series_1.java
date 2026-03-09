// Program to find sum of the series s = 1/3 + 2/5 + 3/7 + ...... + n/m
import java.util.*;
public class Series_1
{
    public static void main (String args[])
    {
       Scanner sc = new Scanner(System.in);
       int n ,i,j ;double s = 0.0;
       System.out.println("ENTER THE LAST NUMERATOR");
       n = sc.nextInt();
       for(i = 1,j = 3;i <= n; i++ ,j = j + 2)
       {
           s = s+(double)i/j;
       }    
       System.out.println("SUM = "+s);
    }
}    
    
 