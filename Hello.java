import java. util.Scanner;

public class Hello
{   
    public static void main (String[] args)
    {
        System.out.println("Please enter your name:");
        String name = new Scanner(System.in).next();
        
        System.out.println("Hi "+name+"!");
    }
}    