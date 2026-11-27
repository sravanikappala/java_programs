public class bankdemo {
    public static void main(String[] args) {
        SavingAcc s = new SavingAcc(2222, 4);
        s.calculateInterest();
        CurrentAcc c = new CurrentAcc(4444, 12);
        c.calculateInterest();
    }
    
}
