// Write a program in java to input a character. Display next 5 characters.
import java.util.*;
public class Program1
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER A CHARACTER.");
        char n = sc.next().charAt(0);
        int ni = (int)n;int i;
        for(i=1; i<=5; i++)
           System.out.println((char)(ni+i));
    }    
}    