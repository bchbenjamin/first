// Write a program to calculate and display the greatest of 3 
//integer numbers and the smallest of 3 integer numbers using functions
public class ChandrashekarVI
{
    public int greatest(int a,int b,int c)
    {
        int max = 0;
        if(a>b)
        {
            max = a;
            if (a>c)
                max = a;
            else
                max = c;
        }  
        else if(b>a)
        {
            max = b;
            if (b>c)
                max = b;
            else    
                max = c;
        } 
        return (max);
    }  
    public int smallest(int a,int b,int c)
    {
        int min = 0;
        if(a<b)
        {
            min = a;
            if (a<c)
                min = a;
            else
                min = c;
        }  
        else if(b<a)
        {
            min = b;
            if (b<c)
                min = b;
            else    
                min = c;
        } 
        return (min);
    }
    public static void main(String args[])
    {
        ChandrashekarVI c = new ChandrashekarVI();
        c.greatest(1,2,3);
        c.smallest(1,2,3);
    }    
}    