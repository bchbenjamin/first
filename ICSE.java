import java.util.*;
public class ICSE
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER MARKS IN MATH,SCIENCE AND ENGLISH");
        int m = sc.nextInt();
        int s = sc.nextInt();
        int e = sc.nextInt(); 
        // If the highest marks secured is 100 then ,percentage = marks, so no calculation of percentage
        if(m>=80 && s>=80 && e>=80)
            System.out.println("Pure-science");
        else if(m>=60 && s>=80 && e>=80)
            System.out.println("Bio-science");
        else if(m>=60 && s>=60 && e>=60)
            System.out.println("Commerce");
    }
}