import java.util.Scanner;
public class Switch{
    public static void main(String[] args) {
        int ch;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your choice:...");
        ch = sc.nextInt();
        switch(ch) {
            case 1:
                System.out.println("sunday");
                break;
            case 2:
                System.out.println("monday");
                break;
            case 3:
                System.out.println("tuesday");
                break;

        }
        
    }
}