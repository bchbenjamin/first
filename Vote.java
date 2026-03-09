import java . util . * ;
public class Vote
{
    public static void main ( String args [] )
    {
        Scanner sc = new Scanner (System . in );
        System.out.println ("ENTER NAME");
        String n = sc.nextLine();
        System.out.println ("ENTER AGE");
        int a = sc.nextInt ();
        if(a<=130)
        { 
            if(a<18)
               System.out.println ("NOT ELIGIBLE TO VOTE !");
            else 
               System.out.println (" ELIGIBLE TO VOTE !");
            }       
        else
            System.out.println ("DO NOT LIE !");
        }
    }        


   
