
import java.util.*;
public class Cab_service
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("ENTER TAXI NAME");
        String tn = sc.nextLine();
        System.out.println("ENTER TAXI NUMBER");
        double n = sc.nextDouble();
        System.out.println("ENTER PASSENGER NAME");
        String pn = sc.nextLine();
        double a = 0.0;
        if(a<=1.0)
           a = a*25.0;
        if(a>1.0&&a<=5.0)
           a = a*30.0;
        if(a>5.0&&a<=10.0)
           a = a*35.0;  
        if(a>10.0&&a<=20.0)
           a = a*40.0; 
        if(a>20.0)
           a = a*45.0; 
    }
}    
           