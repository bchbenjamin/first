import java.util.*;
public class Check
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
char n;
int i,a=0,b=0,c=0;
System.out.println("ENTER A NUMBER");
for(i=1;i<=20;i++)
{
n=sc.next().charAt(0);
if(Character.isUpperCase(n))
{
System.out.println(Character.toLowerCase(n)+ "is converted from upper case to lower case");
}
if(Character.isLowerCase(n))
{
Character.toUpperCase(n);
System.out.println(Character.toUpperCase(n)+ "is converted from lower case to upper case");
}
}
}
}