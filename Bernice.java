import java.util.*;
public class Bernice
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER :-");
        System.out.println("'u'TO KNOW ABOUT \"UNIKAL\"");
        System.out.println("'b'TO KNOW ABOUT \"BAY\"");
        char a = sc.next().charAt(0);
        Unikal ul = new Unikal();
        Bay b = new Bay();
        if(a =='u')
        {   
            ul.fool();
            ul.touringCar();
        }
        if(a=='b')
            b.banDirtyDog();
        math p = new math();
        p.per();
    }
}    