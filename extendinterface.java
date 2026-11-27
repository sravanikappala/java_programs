public class extendinterface {
    public static void main(String[] args) {
        google g = new google();
        g.verifyUPI();
        g.pay(500);
        visacard v = new visacard();
        v.verifycard();
        v.pay(700);
        
    }
    
}
