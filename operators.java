import java.util.Scanner;

public class operators{
    public static void main(String[] args){
        int a,b;
        int c =0;
        int ch;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();
        
        System.out.println("enter choice: ");
        ch = sc.nextInt();
        System.out.println("1.add,2.sub,3.mul,4.div,5.rem ");
        switch(ch) {
            case 1:
                c = a+b;
                break;
            case 2:
                c = a-b;
                break;
            case 3:
                c = a*b;
                break;
            case 4:
                c = a/b;
                break;
            case 5:
                c = a%b;
                break;
            default:
                System.out.println("invalid operator");                
        }
        System.out.println(c);

    }
    
}
