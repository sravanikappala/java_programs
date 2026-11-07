import java.util.Scanner;

public class fequencyletters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter Name of student:");
        String str = sc.nextLine();
        char[] ch = str.toCharArray();
        System.out.println("the occured charectors are::");
        for(int k =0;k<ch.length;k++)
        {
            System.out.println(ch[k]);
        }
        
        System.out.println("fequency of each letter::");
        for (int i = 0;i<ch.length;i++)
        {
            if (ch[i] == ' ' || ch[i] == '\0')
                continue;
            int count = 1;
            
            for (int j = i+1;j<ch.length;j++)
            {
                if (ch[i] == ch[j]){                
                    count++;
                    ch[j] ='\0';
                }
            }
            System.out.println(ch[i] + "=" + count);
        }

            

        }
    }
    

