import java.util.*;
public class Write
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER CHARACTER:");
        char a = sc.next().charAt(0);
        char a1 = Character.toUpperCase(a);
        char a2 = Character.toLowerCase(a);
        boolean a3 = Character.isDigit(a);
        if(a1==a)
            System.out.println("UPPER CASE : true");
        else
            System.out.println("UPPER CASE : false");
        String x = "Sample";
        if (a3 = true)
            x= "LETTER : false \n NUMBER : true";
        else
            x= "LETTER : false \n NUMBER : false \n ";
        System.out.println(x);
    }
}