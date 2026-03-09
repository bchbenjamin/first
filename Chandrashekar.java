/* 11111
   2222
   333
   44
   5
*/
public class Chandrashekar
{
    public static void main (String args[])
    {
        int i; int j;int benjamin = 0;
        for(i=5;i>=1;i--)
        {
            benjamin++;
            for(j=1;j<=i;j++)
            {
                System.out.print(benjamin);
            }    
            System.out.println();
        }    
    }    
}    