import java.util.*;
public class LuckyNumber
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        char n = sc.next().charAt(0);
        long a = Math.round(Math.random()*100.0);int x;
        System.out.println("here is your lucky character for the time :-");
        if(n == 'a'||n == 'A')
           x = 1; 
        else if(n == 'b'||n == 'A')
           x = 2;
        else if(n == 'c'||n == 'A')
           x = 3;
        else if(n == 'd'||n == 'A')
           x = 4;
        else if(n == 'e'||n == 'A')
           x = 5;
        else
           x = 10;
        long b = Math.abs(a-x);
        System.out.println((char)b);
    }
}    