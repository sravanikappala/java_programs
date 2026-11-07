import java.util.Scanner;
public class Factorial{
    public static void main(String[] arg){
        int i,n,f=1;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter  n value: ");
        n = sc.nextInt();
        for(i =1;i<=n;i++){
            f=f*i;
        }
        System.out.println("the foctorial is :" +f);

    }
}