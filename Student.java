import java.util.*;
public class Student
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        int m,i;
        int a=0, b=0;
        for(i=1;i<=100;i++)
        {
            System.out.println("ENTER THE MARKS");
            m=sc.nextInt();
            if(m>=85&&m<=99)
                a++;
            if(m<=39&&m>=0)
                b++;
        }
        System.out.println("NUMBER OF STUDENTS WHO SCORED 85 AND ABOVE :-"+a);
        System.out.println("NUMBER OF STUDENTS WHO SCORED 39 AND BELOW :-"+b);
    }
}