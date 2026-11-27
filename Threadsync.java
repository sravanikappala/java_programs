public class Threadsync {
    public static void main(String[] args) {
        seatsyn s = new seatsyn();
        Mythread t1 = new Mythread(s,"ram");
        Mythread t2 = new Mythread(s,"sitha");
        t1.start();
        t2.start();
        
    }
    
}
