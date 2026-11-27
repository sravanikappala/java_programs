public class Threadgrp {
    public static void main(String[] args) {
        ThreadGroup tg = new ThreadGroup("gangstars");
        Mythreadgrp t1 = new Mythreadgrp(tg,"sravani");
        Mythreadgrp t2 = new Mythreadgrp(tg,"rakesh");
        t1.start();
        t2.start();
        System.out.println("the grp name is: "+tg.getName());

    }
    
}
