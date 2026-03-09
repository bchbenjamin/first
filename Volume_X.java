/* Write a class with the name Volume that computes the volume of a cube,a sphere and a cuboid 
using the following functions
void cube(int s)
double sphere(double r)
int cuboid(int l, int b, int h)

Formula :-
cube = s*s*s
sphere = 4/3*(22/7)*r*r*r
cuboid = l*b*h

Write a main method to create an object and call the above functions */
public class Volume_X
{
    public void cube(int s)
    {
        int v = s*s*s;
        System.out.println("VOLUME OF THE CUBE = "+v);
    }
    public double sphere(double r)
    {
        double v = (4/3)*(22/7)*r*r*r;
        return v;
    }
    public int cuboid(int l, int b, int h)
    {
        int v = l*b*h;
        return v;
    }
    public static void main(String args[])
    {
        Volume_X object = new Volume_X();
        object.cube(3);
        double s = object.sphere(4);
        int c = object.cuboid(5,6,7);
        System.out.println("VOLUME OF A SPHERE = "+s);
        System.out.println("VOLUME OF A CUBOID = "+c);
    }
}