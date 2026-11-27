
 
import java.util.Scanner;
public class gradesconst {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Grades g;
        System.out.println("enter details:");
        System.out.println("enter name");
        String name = sc.next();
        System.out.println("enter marks");
        int marks = sc.nextInt();
        g = new Grades(name,marks);
        g.display();
        g.calculation();

    }
    
}
