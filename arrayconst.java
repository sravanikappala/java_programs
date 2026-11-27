import java.util.Scanner;
public class arrayconst {
    public static void main(String[] args) {
        int a[],n;
        int i;
        Array t;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n value");
         n = sc.nextInt();
        a = new int[n];
        System.out.println("enter values:   ");
        for(i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        t = new Array(a,n);
        t.display();

    }
    
}
