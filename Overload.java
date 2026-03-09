/* Design a class to overload a function as follows
void compare(int,int){compare 2 integer values and print the greater one}
void compare(char,char){to compare the numerical value and print with }
*/
public class Overload
{
    public void compare(int a,int b)
    {
        if(a>b)
            System.out.println("THE GREATEST NUMBER IS"+a);
        else
            System.out.println("THE GREATEST VALUE IS"+b);
    }
    public void compare(char a,char b)
    {
        int x = (int)a;
        int y = (int)b;
        if(x>y)
            System.out.println("THE GREATEST VALUE IS"+a);
        else
            System.out.println("THE GREATEST VALUE IS"+b);
    }
    public void compare(String a, String b)
    {
        int m = a.length();
        int n = b.length();
        if(m>n)
            System.out.println("THE GREATEST VALUE IS"+a);
        else
            System.out.println("THE GREATEST VALUE IS"+b);
    }
    public static void main(String args[])
    {
        Overload ob = new Overload();
        ob.compare(1,2);
        ob.compare('a','b');
        ob.compare("Benjamin","Christopher");
    }
}
