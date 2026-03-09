/* Write a program in java to calculate and display the area of a square, rectangle, circle and triangle using the 
following functions

public void square(int s)
public int rectangle(int l, int b)
public double circle(double r)
public double triangle(double b, double h)

Write a main method to create an object and call the above functions */
public class Area_X
{
    public void square(int s)
    {
        int a = s*s;
        System.out.println("AREA OF THE SQUARE = "+a);
    }
    public int rectangle(int l, int b)
    {
        int a = l*b;
        return a;
    }
    public double circle(double r)
    {
        double a = (22/7)*Math.pow(r,2);
        return a;
    }
    public static void main(String args[])
    {
        Area_X ar = new Area_X();
        ar.square(123);
        int r = ar.rectangle(456,789);
        System.out.println("AREA OF THE ="+r);
        double c = ar.circle(098.0);
        System.out.println("AREA OF THE ="+c);
    }
}