
import java.util.Scanner; 
public class passfail {
    public static void main(String[] args) {
        int i ,j;
        int marks[][];
        int n,m;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of students: ");
        n = sc.nextInt();
        System.out.println("enter no of subjects:  ");
        m = sc.nextInt();
          marks = new int[n][m];
          for (i=0;i<n;i++) {
            boolean pass = true;
            for(j=0;j<m;j++) {
                marks[i][j] = sc.nextInt();
                if (marks[i][j] < 40) {
                    pass = false;
                }
            }
            if (pass) {
                System.out.println("status = pass");
            } else {
                System.out.println("status = fail");
            }

          }
    
}
}
