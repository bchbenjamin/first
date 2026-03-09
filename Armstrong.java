public class Armstrong
{
    public static void main(int n)
    {
        int a,num,s=0;
        num=n;
        while(n>0)
        {
            a=n%10;
            s=s+a*a*a;
            n=n%10;
        }
        if(num==s)
            System.out.println(num+" is an armstrong number");
        else
            System.out.println(num+" is not an armstrong number");
    }
}