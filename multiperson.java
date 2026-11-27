 class multiperson {
    String name;
    int age;
    multiperson(String name,int age)
    {
        this.name = name;
        this.age = age;
    }    
}
class Student extends multiperson
{
    int rollno;
    Student(String name,int age,int rollno)
    {
        super(name, age);
        this.rollno = rollno;
    }
}
class Clgstuduent extends Student{
    String clgname;
    Clgstuduent(String name,int age,int rollno,String clgname)
    {
        super(name, age, rollno);
        this.clgname = clgname;
    }
    void display(){
        System.out.println("name is:"+name);
        System.out.println("age is:"+age);
        System.out.println("rollno is "+rollno);
        System.out.println("clgname:"+clgname);
    
    }
}


