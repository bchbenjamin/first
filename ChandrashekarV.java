/* 12345
* 2345
* 345
* 45
* 5
*/
public class ChandrashekarV
{
    public static void main(String args[])
    {
        int i,j;
        for(i=5;i>=1;i--)
        {
            int o=6;
            for(j=1;j<=i;j++)
            {
                o--;
                System.out.print(o);
                System.out.print("\t");
            }
            System.out.println();
        }
    }
}