import java.util.*;
public class SwitchCase
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER c FOR CUBE,s FOR SPHERE, AND u FOR CUBOID");
        char u = sc.next().charAt(0);
        int vc;
        switch (u)
        {
            case 'c' : 
            {
                System.out.println("ENTER SIDE");
                int s = sc.nextInt();
                vc = s*s*s;
                System.out.println("VOLUME OF CUBE = "+vc);
            }
            break;
            case 's' : 
            {
                System.out.println("ENTER RADIUS");
                int r = sc.nextInt();
                vc = (4/3)*(22/7)*r*r*r;
                System.out.println("VOLUME OF CUBOID = "+vc);
            }
            break;
            case 'u' : 
            {
                System.out.println("ENTER LENGTH,BREADTH AND HEIGHT");
                int l = sc.nextInt();
                int b = sc.nextInt();
                int h = sc.nextInt();
                vc = l*b*h;
                System.out.println("VOLUME OF CUBOID = "+vc);
            }
            break;
            default :
                System.out.println("WRONG CHOICE");
        }
    }
}