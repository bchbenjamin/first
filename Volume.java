import java . util . * ;
public class Volume
{
    public static void main ( String args [] )
    {
        Scanner sc = new Scanner (System . in );
        double s , l , b ;
        System.out.println ("ENTER SIDE");
        s = sc.nextDouble () ;
        double v = Math.pow (s,3);
        System.out.println ("ENTER LENGTH");
        l = sc.nextDouble () ;
        System.out.println ("ENTER BREADTH");
        b = sc.nextDouble () ;
        System.out.println ("ENTER HEIGHT");
        double v1 , h = sc.nextDouble () ;
        v1 = l * b * h ;
        System.out.println ("VOLUME OF THE CUBE WITH SIDE "+s+" IS "+v);
        System.out.print ("VOLUME OF THE CUBOID WITH LENGTH ="+l);
        System.out.print (", BREADTH ="+b+", HEIGHT ="+h);
        System.out.println ("IS ="+v1);
    }
}    
