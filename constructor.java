import java.util.Scanner;
public class constructor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of cars:  ");
        int n = sc.nextInt();
        vehicle carArr[] = new vehicle[n];
        int i;
        for(i = 0;i<n;i++){
            System.out.println("enter " + i+1+"car details: ");
            System.out.println("enter brand:");
            String brand = sc.nextLine();
            sc.nextLine();
            System.out.println("enter colour: ");
            String colour = sc.nextLine();
            sc.nextLine();
            System.out.println("enter price: ");
            double price = sc.nextDouble();
            sc.nextLine();
            carArr[i] = new vehicle(brand,colour,price);
        }
        System.out.println("all cars details:");
        for(i =0;i < n;i++){            
            carArr[i].displayDetails();
        }        
    
}
}

