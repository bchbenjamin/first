/* 
5   5   5   5   5
4   4   4   4
3   3   3
2   2
1
*/
public class ChandrashekarII
{
    public static void main (String args[])
    {
        int i; int j;int bs = 8;
        for(i=5;i>=1;i--)
        {
            bs--;
            for(j=1;j<=i;j++)
            {
                System.out.print(bs);
                System.out.print("\t");
            }    
            System.out.println();
        }    
    }    
} 
   