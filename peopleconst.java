import java.util.Scanner;
public class peopleconst {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        People p;
        System.out.println("enter details:");
        System.out.println("enter name:");
        String name = sc.next();
        System.out.println("enter age:");
        int age = sc.nextInt();
        System.out.println("enter phone:");
        int phno = sc.nextInt();
        System.out.println("enter address:");
        String Add = sc.next();
        p = new People(name,age,phno,Add);
        p.display();        
    }
    
}
