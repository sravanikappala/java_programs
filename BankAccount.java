abstract class BankAccount {
    int accnum;
    int balance;
    BankAccount(int accnum,int balance)
    {
        this.accnum = accnum;
        this.balance = balance;
    }
    abstract void calculateInterest();    
}
class SavingAcc extends BankAccount {
    SavingAcc(int accnum,int balance){
        super(accnum,balance);
    }
    void calculateInterest(){
        System.out.println(balance*2);
}
}
class CurrentAcc extends BankAccount {
    CurrentAcc(int accnum,int balance){
        super(accnum,balance);
    }
    void calculateInterest(){
        System.out.println(balance*4);
    }

}
