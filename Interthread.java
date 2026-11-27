public class Interthread {
    public static void main(String[] args) {
        Boxinnerthread b = new Boxinnerthread(30);
        Thread t1 = new Thread(()->b.consumer());
        Thread  t2 = new Thread(()->b.producer());
        t1.start();
        t2.start();
    }
    
}
