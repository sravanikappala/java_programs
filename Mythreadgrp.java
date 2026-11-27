 class Mythreadgrp extends Thread {
    ThreadGroup tg;
    String Name;
    public Mythreadgrp(ThreadGroup tg,String name){
        super(tg,name);
    }
    public void run(){
        System.out.println("the name of grp currently working is :"+getName());
    }
    
}
