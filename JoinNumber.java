import java.util.*;
public class JoinNumber
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER 2 INTEGERS");
        int a = sc.nextInt();
        int b = sc.nextInt();
        String A = Integer.toString(a);
        String B = Integer.toString(b);
        System.out.println("THE NUMBER AFTER JOINING IS "+A+B);
    }    
}