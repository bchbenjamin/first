/*
1   1   1   1   1
2   2   2   2
3   3   3
4   4
5
*/
public class ChandrashekarIII
{
    public static void main (String args[])
    {
        int i; int j;int bs = 0;
        for(i=5;i>=1;i--)
        {
            bs++;
            for(j=1;j<=i;j++)
            {
                System.out.print(bs);
            }    
            System.out.println();
        }    
    }    
}