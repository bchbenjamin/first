import java.util.*;
public class Case
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER 1 OR 2 :-");
        int u = sc.nextInt();
        switch (u)
        {
            case 1:
            {
                for(int i=65; i<=69; i++)
                    System.out.println((char)i);
                break;
            } 
            case 2:
            {
                char a='z'; int z=(int)a;int v=z-4;
                for(int j=v; j<=z; j++)
                    System.out.println((char)j);
                break;
            }    
            default:
                System.out.println("WRONG CHOICE (be lost and don't be found)");
        }    
    }    
}    