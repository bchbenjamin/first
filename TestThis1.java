class Student20
{  
    int rollno;  
    String name;  
    float fee;  
    Student20(int rollno,String name,float fee)
    {  
        rollno=rollno;  
        name=name;  
        fee=fee;
    }  
    public void display()
    {
        System.out.println(rollno+" "+name+" "+fee);
    }  
}
class TestThis1
{  
    public static void main(String args[])
    {  
        Student20 s1=new Student20(111,"ankit",5000f);  
        Student20 s2=new Student20(112,"sumit",6000f);  
        s1.display();  
        s2.display();  
    }
}