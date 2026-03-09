/*
    1
   22
  333
 4444
55555     
*/
public class ChandrashekarIV
{
    public static void main(String args[])
    {
        int i; int j; int bs, b;
        for (i=1; i<=5; i++)
        {
            b = 5-i;
            for(bs=1; bs<=b; bs++)
            {
                System.out.print("\t");
            }
            for(j=1;j<=i; j++)
            {
                System.out.print(i);
                System.out.print("\t");
            }
            System.out.println();
        }    
    }
}
