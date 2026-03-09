/* Write a program in java to check if a number is odd or even using functions
public int check(int n)
Create an object inside the main method and ___*/
import java.util.*;
public class OddOrEven
{
    public int check(int n)
    {
        if(n%2 == 0)
            return(0);       
        else
            return(1);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER AN INTEGER NUMBER");
        int u = sc.nextInt();
        OddOrEven c = new OddOrEven();
        int x = c.check(u);
        if(x == 0)
            System.out.println("THE NUMBER IS AN EVEN NUMBER");
        else
            System.out.println("THE NUMBER IS AN ODD NUMBER");
    }
}