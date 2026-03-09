import java.util.*;
public class show
{
    public static void main(String args[])
    {
         Scanner sc = new Scanner(System.in);
         char ch;
         System.out.println("ENTER CHARACTER");
         ch = sc.next().charAt(0);
         if(Character.isLetter(ch)==true)
         {
              char ch1 = ch;
              if(Character.toUpperCase(ch1)==ch)
                  System.out.println("UPPER CASE LETTER");
              else
                  System.out.println("LOWER CASE LETTER");
         }
         else if (Character.isDigit(ch)==true)
             System.out.println("IT IS A NUMBER");
         else
             System.out.println("IT IS A SPECIAL CHARACTER");
    }
}    