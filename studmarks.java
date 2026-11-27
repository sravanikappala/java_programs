 class studmarks {
    int m[];
    int n;
     public studmarks(int m[],int n)
     {
        this.m = m;
        this.n = n;
     }
     void calculatemarks()
     {
        int s = 0;
        for(int i = 0;i<n;i++){
            s = s+m[i];
        }
        System.out.println("sym is"+s);
     }
    
}
