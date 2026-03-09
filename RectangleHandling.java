public class RectangleHandling
{
    public void area (int l, int b)
    {
        int a = l*b;
        System.out.println(a);
    }
    public int perimeter(int l, int b)
    {
        int p = 2*(l+b);
        return(p);
    }
    public double diagonal(int l, int b)
    {
        double d = Math.sqrt(l*l + b*b);
        return(d);
    }
    public static void main(String args[])
    {
        RectangleHandling r = new RectangleHandling();
        int p = r.perimeter(2,8);
        System.out.println("Perimeter = "+p);
        double d = r.perimeter(2,537);
        System.out.println("Diagonal ="+d);
    }
}