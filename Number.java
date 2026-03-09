import java . util . * ;
public class Number
{
    public static void main ( String args [] )
    {
        Scanner sc = new Scanner (System . in );
        System.out.println ("ENTER A TWO-DIGIT NUMBER");
        int n = sc.nextInt();
        if (n>=10&&n<=100)
        {
            int a = n/10 ,b = n%10 ;
            int x = a+b , y = a*b ;
            int z = x+y ;
            if (n==z)
                System.out.println ("SPECIAL TWO-DIGIT NUMBER"); 
            else 
                System.out.println (" NOT A SPECIAL TWO-DIGIT NUMBER");
            }
        else 
            System.out.println (" NOT A TWO-DIGIT NUMBER");  
        }
    }        
            
