

abstract  class AbstBank {
    abstract void calculateInterest();    
}
class SBI extends AbstBank{
    double amount ,rate;
    public SBI(double amount,double rate)
    {
        this.amount = amount;
        this.rate = rate;
    }
    void calculateInterest(){
        double total = amount * rate/100;
        System.out.println("amount total is"+total);

    }

}


