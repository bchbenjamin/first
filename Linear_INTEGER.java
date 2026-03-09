import java.util.*;
public class Linear_INTEGER
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[10];
        int i, max = -999999, min = 999999;
        System.out.println("ENTER ELEMENTS IN THE ARRAY");
        for (i=0; i<10; i++ )
        {
            a[i]= sc.nextInt();
            if (a[i]>max)
                max = a[i];
            if (a[i]<min)
                min = a[i];
        }    
        System.out.println("THE LEARGEST NUMBER IS : "+max);    
        System.out.println("THE SMALLEST NUMBER IS : "+min);  
    }    
}    