import java.util.Scanner;
public class marksrecord {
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
          int highest= 0;
          int goodstud = 0;
        for (i = 0;i<n;i++){
            int total = 0;
            System.out.println(i+1 + " " + "for student");
            for(j = 0;j<m;j++) {
                System.out.println(j+1 + " " + "for subject");
                marks[i][j] = sc.nextInt();
                total = total +marks[i][j];
            }
            System.out.println("total marks for "+ (i+1) + " " + total);
            float avg = total/n;
            System.out.println("avg marks for "+ (i+1) + " " + avg);
            if (total>avg) {
                System.out.println("best student");
            } else {
                System.out.println("have to improve more");
            }
            System.out.println(total);
            if (  total > highest) {
                highest = total;
                goodstud = i+1;               
                
            }
        }
        System.out.println("heigh total marks are:" +highest);
        System.out.println("student"+ goodstud + "got high total sum");        
        }      

    }
    

