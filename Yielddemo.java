public class Yielddemo {
    public static void main(String[] args) {
        MythreadyieldA t1 = new MythreadyieldA();
        MythreadyieldB t2 = new MythreadyieldB();
        t1.start();
        t2.start();
    }
    
}
