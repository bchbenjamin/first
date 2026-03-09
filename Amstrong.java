public class Amstrong
{
    public static void main(String args[])
    {
        int i=0;int j=0;int n=0;
        for(n=1; n>=5; n++)
        {
            for(i=5; i<=1; i--)
            {
                for(j=1; j<=i; j++)
                {
                    System.out.print(n++ +"\t");
                    System.out.println();
                }
            }
        }
    }
}