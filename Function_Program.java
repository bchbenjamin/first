//Write a program in java to calculate and display the sum, product and difference using the following functions.
// void sum(int x,int y)
// int prod(int m,int n)
// int diff(int a,int b)
public class Function_Program
{
    public void sum(int x,int y)
    {
        int sum = x+y;
        System.out.println(sum);
    }    
    public int prod(int m,int n)
    {
        int prod = m*n;
        return(prod);
    }    
    public int diff(int a,int b)
    {
        int diff = a-b;
        return(diff);
    }    
    public static void main(String args[])
    {
        Function_Program s = new Function_Program();
        s.sum(3,4);
        int p = s.prod(5,6);
        System.out.println(p);
        int d = s.diff(7,8);
        System.out.println(d);
    }    
}    