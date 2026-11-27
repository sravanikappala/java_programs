 class MythreadyieldA extends Thread {
    public void run(){
        for(int i = 0;i<3;i++){
            System.out.println("A is running");
            try{
                Thread.sleep(2000);
            }
            catch(Exception e){
                System.out.println(e);
            }
            Thread.yield();
        }
    }    
}
class MythreadyieldB extends Thread {
    public void run(){
        for(int j = 0;j<3;j++){
            System.out.println("B is running");
        }
    }
}
