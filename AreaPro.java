// Write a program in JAVA to overload a function as follows
// 1) double calculate(double a, double b)
// 2) int calculate(int a, int b)
// 3) void calculate(float a,float b)
// 4) double calculate(double a)
public class AreaPro
{
    public double calculate(double a,double b)
    {
        double x = a+b;
        return(x);
    }
    int calculate(int a,int b)
    {
        int y = a+b;
        return(y);
    }
    public void calculate(float a,float b)
    {
        float m = a-b;
        System.out.println("Difference = "+m);
    }
    public double calculate(double a)
    {
        return(Math.sqrt(a));
    }
    public static void main(String args[])
    {
        AreaPro ob = new AreaPro();
        double x = ob.calculate(10.0,5.0);
        int y = ob.calculate(5,3);
        ob.calculate(2.0f,5.0f);
        double z = ob.calculate(100.0);
        System.out.println("sum = "+x);
        System.out.println("quotient = "+y);
        System.out.println("product = "+z);
    }
}