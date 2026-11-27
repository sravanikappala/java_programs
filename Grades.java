public class Grades {
    
    String name;
    int marks;
    public Grades(String name,int marks){
        this.name = name;
        this.marks = marks;
    }
    public void display(){
        System.out.println("name: "+name+"marks: "+marks);
    }
    void calculation(){
        if(marks>90){
            System.out.println("A");
        }else if(marks>80){
            System.out.println("B");
        }else if(marks>50){
            System.out.println("E");
        }else {
            System.out.println("f");
        }
    }
        
    }
    

