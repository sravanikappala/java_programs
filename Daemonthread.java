public class Daemonthread {
    public static void main(String[] args) {
        Musicdaemon m = new Musicdaemon();
        m.setDaemon(true);
        m.start();
        System.out.println("application is running");
        for(int i = 0;i<4;i++){
            System.out.println(i);
        }
    }
    
}
