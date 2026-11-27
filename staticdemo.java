import java.util.Scanner;
public class staticdemo {
    public static void main(String[] args) {
        int i,n;
        
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of students");
        n = sc.nextInt();
        studentstatic[] s = new studentstatic[n];
        for(i=0;i<n;i++)
        {
            System.out.println("enter name");
            String name = sc.next();
            System.out.println("enter roll number");
            int r = sc.nextInt();
            System.out.println("enter college name");
            String clg = sc.next();
            s[i] = new studentstatic(name,r,clg);
        }
        for(i=0;i<n;i++)
        {
            s[i].display();
        }
        studentstatic.displayclg();

        



    }
    
}
