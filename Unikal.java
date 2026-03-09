import java.util.*;
public class Unikal
{
    public static void fool()
    { 
        System.out.println("UNIKAL IS A FOOL !");
    }
    public static void touringCar()
    { 
        System.out.println("UNIKAL WENT FOR A TOUR !");
    }
    public static void goodBoy()
    { 
        System.out.print("UNIKAL IS A GOOD BOY ! MOST PROBABLY HE WOULDN'T GONE FOR TOUR OR HASN'T DESTROYED OUR CLOTHES");
        System.out.println(" OR ANY OTHER THING ... .");
    }
    public static void hotDog()
    { 
        System.out.println("UNIKAL IS A HOT-DOG !");
    }
    public static void unikalTime()
    {
        long jan,feb,mar,apr,may,jun,jul,aug,sep,oct,nov,dec ;
        Scanner sc = new Scanner (System.in);
        System . out . println ("ENTER NUMBER OF COMPLETE JANUARIES");
        jan = sc.nextLong();
        System . out . println ("ENTER NUMBER OF COMPLETE FEBRUARIES");
        feb = sc.nextLong();
        System . out . println ("ENTER NUMBER OF COMPLETE MARCHS");
        mar = sc.nextLong();
        System . out . println ("ENTER NUMBER OF COMPLETE APRILS");
        apr = sc.nextLong();
        System . out . println ("ENTER NUMBER OF COMPLETE MAYS");
        may = sc.nextLong();
        System . out . println ("ENTER NUMBER OF COMPLETE JUNES");
        jun = sc.nextLong();
        System . out . println ("ENTER NUMBER OF COMPLETE JULIES");
        jul = sc.nextLong();
        System . out . println ("ENTER NUMBER OF COMPLETE AUGUSTS");
        aug = sc.nextLong();
        System . out . println ("ENTER NUMBER OF COMPLETE SEPTEMBERS");
        sep = sc.nextLong();
        System . out . println ("ENTER NUMBER OF COMPLETE OCTOBERS");
        oct = sc.nextLong();
        System . out . println ("ENTER NUMBER OF COMPLETE NOVEMBERS");
        nov = sc.nextLong();
        System . out . println ("ENTER NUMBER OF COMPLETE DECEMBERS");
        dec = sc.nextLong();
        System . out . println ("ENTER NUMBER OF REMAINING DAYS");
        long a = sc.nextLong();
        long jan2 = jan * 31 , feb2 = feb * 28 , mar2 = mar * 31 ;
        long apr2 = apr * 30 , may2 = may * 31 , jun2 = jun * 30 ;
        long jul2 = jul * 31 , aug2 = aug * 31 , sep2 = sep * 30 ;
        long oct2 = oct * 31 , nov2 = nov * 30 , dec2 = dec * 31 ;
        long e = jan2 + feb2 + mar2 + apr2 + may2 + jun2 + jul2 + aug2 + sep2 + oct2 + nov2 + dec2 + a;
        System . out . println ("UNIKAL lived here for "+e+" days");
    }    
}    