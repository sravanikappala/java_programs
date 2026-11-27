class studentstatic {
    String name;
    int r;
     static String clg;
    public studentstatic(String name,int r,String clg){
        this.name = name;
        this.r = r;
        this.clg = clg;
    }
    void display()
    {
        System.out.println("name is"+name+"roll is"+r+"college is"+clg);
    }
    static void displayclg(){
        System.out.println("clf is"+clg);

    }
    
}
