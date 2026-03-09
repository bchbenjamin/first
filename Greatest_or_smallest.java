import java.util.*;
public class Greatest_or_smallest
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER 3 INTEGER NUMBERS.");
        long a = sc.nextLong(), b = sc.nextLong(), c = sc.nextLong(),g=0,s=0;
        g=(a>b && a>c)?a:(g=(b>a && b>c)?b:(g=(c>b && c>a)?c:0));
        s=(a<b && a<c)?a:(s=(b<a && b<c)?b:(s=(c<b && c<a)?c:0));
        System.out.println("THE GREATEST NUMBER IS "+g);
        System.out.println("THE SMALLEST NUMBER IS "+s);
    }
}    
        
        
        
        
        