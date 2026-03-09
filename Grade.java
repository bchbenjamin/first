

// PROGRAM 1 . VIII B
import java.util.*;
public class Grade
{
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("ENTER NAME");
        String n = sc.nextLine();
        double ph = 0.0,c = 0.0,b = 0.0;
        System.out.println("ENTER MARKS IN PHYSICS,CHEMISTRY,AND BIOLOGY RESPECTIVELY:");
        System.out.print("\t");ph = sc.nextDouble();c = sc.nextDouble();b = sc.nextDouble();
        double t = ph + c + b, p = t/75.0*100.0;
        if(p>=0.0 && p<=100.0)
        {
            if(p>=80.0)
               System.out.println("DISTINCTION");
            if(p>=60.0 && p<80.0)
               System.out.println("1st DIVISION");   
            if(p>=45.0 && p<60.0)
               System.out.println("2nd DIVISION"); 
            if(p>=40.0 && p<45.0)
               System.out.println("PASS");
            if(p<40.0)
               System.out.println("FAIL");
        }
    }
}    
   