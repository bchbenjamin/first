import java.util.*;
public class LinearInteger
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println();
        int a[] = new int[10];
        int i ;
        System.out.println("ENTER ELEMENTS IN THE ARRAY");
        for(i=0; i<=9; i++)
            a[i] = sc.nextInt();
        int max= a[1],min=a[1];
        for(i=0;i<=9;i++)
        {
            if(a[i]>max)
                max = a[i];
            if(a[i]<min)
                min = a[i];
        }    
        System.out.println("SMALLEST NUMBER = "+min);
        System.out.println("LARGEST NUMBER = "+max);
    }
}    