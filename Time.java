import java.util.*;
public class Time
{
    public static long benjamin(long jan,long feb,long mar,long apr,long may,long jun,long jul,long aug,long sep,long oct,long nov,long dec,long a)
    {
        /*Scanner sc = new Scanner (System.in);
        System . out . println ("ENTER NAME OF THING/PERSON");
        String n = sc.nextLine();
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
        long a = sc.nextLong();*/
        long jan2 = jan * 31 , feb2 = feb * 28 , mar2 = mar * 31 ;
        long apr2 = apr * 30 , may2 = may * 31 , jun2 = jun * 30 ;
        long jul2 = jul * 31 , aug2 = aug * 31 , sep2 = sep * 30 ;
        long oct2 = oct * 31 , nov2 = nov * 30 , dec2 = dec * 31 ;
        long e = jan2 + feb2 + mar2 + apr2 + may2 + jun2 + jul2 + aug2 + sep2 + oct2 + nov2 + dec2 + a;
        return e;
        /* UNIKAL STAYED HERE FOR 954 days . this program was last excecuted on 15th August 2021 */ 
    }
}    

    
        