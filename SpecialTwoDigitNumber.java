import java.util.*;
public class SpecialTwoDigitNumber
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER A TWO DIGIT NUMBER");
        int u = sc.nextInt();
        if(u>=10 && u<=100)
        {
            int s = (u%10)+(u/10);
            int p = (u%10)*(u/10);
            if (u == s+p)
                System.out.println("IT IS A SPECIAL DIGIT NUMBER");
            else
                System.out.println("IT IS NOT A SPECIAL DIGIT NUMBER");
        }
    }
}