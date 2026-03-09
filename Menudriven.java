// Write a menu-driven program to generate the upper case letters from Z to A and lower case letters from a to z as 
//per users choice
// Enter 1 to display upper case letters from Z to A and Enter 2 to display the lower case from a to z
import java.util.*;
public class Menudriven
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1 to display upper case letters from Z to A and Enter 2 to display the lower case from a to z");
        int u = sc.nextInt();
        switch (u)
        {
            case 1 : 
            int a = 90;
            for(a = 90; a>= 65; a--)
                System.out.println((char)a);
            break;
            case 2:
            char b = 'a';
            int c = (int)b;int i;
            for(i=1;i<= 26; i++)
                System.out.println((char)(c++));
            break;    
            default :
                System.out.println("Wrong choice");
        }
    }    
}   