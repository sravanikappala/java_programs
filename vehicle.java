public class vehicle {    
    String brand;
    String colour;
    double price;
    public vehicle(String brand,String colour,double price){
        this.brand = brand;
        this.colour = colour;
        this.price = price;
    }
    public void displayDetails(){
        System.out.println("Brand: " + brand + "colour: " + colour+ "price: " +price);
    }

    
}
