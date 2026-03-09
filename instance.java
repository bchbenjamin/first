public class instance
{
    int a,b,s;//This is an instance variable
    public void main(String args[])
    {
        a = 10;
        b = 20;
    }
    public void calculate()
    {
        s = a + b;
    }
    public void display()
    {
        System.out.println(s);
    }
}