// Write a program to display the following pattern 
//A             65      char x = (char) 65
//BB            66
//CCC           67 
//DDDD          68
//EEEEE         69
public class NewPattern_3
{
    public static void main(String args[])
    {
        int i, j; char x;
        for(i=65;i<=69;i++)
        {
            for(j=65;j<=i;j++)
            {
                 x=(char)i ;
                 System.out.print(x);
            }    
            System.out.println("");
        }            
    }    
}   