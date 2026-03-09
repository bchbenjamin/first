//Program to find sum of the series s=1 - 2 + 3 - 4....n
import java.util.*;
public class Series
{
    static private void main(String[] args)
    {
        Scanner sc =  new  Scanner(System.in);
        System.out.println("ENTER A NUMBER.");
        int n = sc.nextInt();
        int i ,s = 0 ;
        for(i=1;i<=n;i++)
        {
           if (i % 2 == 0)
               s= s-i;
           else
               s = s + i;
        }
        System.out.println("VALUE ="+s);
    }
}    
          