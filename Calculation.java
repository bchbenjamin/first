import java.util.*;
public class Calculation
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        int num,i;
        int s=0,p=1;
        System.out.println("ENTER 10 NUMBERS");
        for(i=1;i<=10;i++)
        {
            num = sc.nextInt();
            if(num%2==0)
                s=s+num;
            else
                p=p*num;
        }
        System.out.println("SUM = "+s);
        System.out.println("PRODUCT = "+p);
    }
}