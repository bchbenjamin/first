/* Design a class to perform the following calculations:-
void check(int m, int n)  -  The function checks and displays the greatest of the two numbers
void compare(int x, int y)  -  The function checks and displays the smallest of the two numbers
Write a main-method to accept 2 integer numbers and create an object of the class and call the above functions */
import java.util.*;
public class Compare
{
    public void check(int m, int n)
    {
        int max = Math.max(m,n);
        System.out.println("THE GREATEST NUMBER OF THE TWO IS = "+max);
    }
    public void compare(int x, int y)
    {
        int min = Math.min(x,y);
        System.out.println("THE SMALLEST NUMBER OF THE TWO IS = "+min);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Compare co = new Compare();
        System.out.println("ENTER TWO NUMBERS :-");
        int a = sc.nextInt(), b = sc.nextInt();
        co.check(a,b);
        co.compare(a,b);
    }
}