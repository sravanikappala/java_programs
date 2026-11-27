 class Boxinnerthread {
    int value;
     public Boxinnerthread(int value){
        this.value = value;
     }
    boolean available = false;
    synchronized void producer() {
        //value = 20;
        available = true;
        System.out.println("produce:"+value);
        notify();
    }
    synchronized void consumer(){
        try{
            while(!available)
            {
                wait();
            }
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println("consumer::"+value);
    }


    
}
