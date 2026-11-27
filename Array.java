public class Array {
    int a[];
    int n;
    public Array(int a[],int n){
        this.a = a;
        this.n = n;
    }
    public void display(){
        int s = 0;
        for(int i = 0;i<n;i++){
            s = s + a[i];
        }
        System.out.println("sum is:  "+ s);
    }
    
}
