import java.util.*;
public class Profit_or_loss
{
    public static void main ( String args [] )
    { 
        Scanner sc = new Scanner (System.in);
        System.out.println("ENTER CP & SP .");
        int CP = sc.nextInt() , SP = sc.nextInt() ;
        if (SP > CP)
        {
            int x = SP - CP ;
            System . out . println ("profit = " +x ) ;
        }
        else
        {
            int x = CP - SP ;
            System . out . println ("loss = " +x ) ;
        }
    }
}    
            
            
        
        