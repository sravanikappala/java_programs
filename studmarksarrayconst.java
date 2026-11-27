import java.util.Scanner;
public class studmarksarrayconst {
    public static void main(String[] args) {
        int m[];
        
        int i,n;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of subjects:");
        n = sc.nextInt();
         m = new int[n];
        for(i =0;i<n;i++){
            m[i] = sc.nextInt();
        }
        studmarks t = new studmarks(m,n);
        t.calculatemarks();

    }
    
}
