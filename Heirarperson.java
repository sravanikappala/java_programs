class Heirarperson {
    String name;
    Heirarperson(String name)
    {
        this.name = name;
    }    
}
class Student extends Heirarperson{
    int marks;
    Student(String name,int marks)
    {
        super(name);
        this.marks = marks;
    }
    void showStudent()
    {
        System.out.println("name Is:"+name);
        System.out.println("marks are:"+marks);
    }
}
class Teacher extends Heirarperson{
    String sub;
    Teacher(String name,String sub)
    {
        super(name);
        this.sub = sub;
    }
    void showTeacher(){
        System.out.println("name:"+name);
        System.out.println("sunject  is ;"+sub);
    }
}
