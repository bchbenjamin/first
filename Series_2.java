//program to find the sum of the series s = 1/2 + 2/3 + 3/4 + 4/5......n/n+1
import java.util.Scanner;
public class Series_2
{
    public static void main (String args [])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER A NUMBER");
        int n = sc.nextInt();
        double s = 0 ; int i;
        for(i = 1;i <= n; i++)
        {
            s = s+(i/((double)i + 1));
        }
        System.out.println("SUM = "+s);
    }
}    