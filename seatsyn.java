 class seatsyn {
    
    synchronized void booking(){
        System.out.println(Thread.currentThread().getName() +"this guy booked ticket");
    }   
    
}
class Mythread extends Thread{
    seatsyn s;
    String name;
    public Mythread(seatsyn s,String name){
        this.s = s;
        this.name = name;

    }
    public void run(){
        s.booking();
    }
}
