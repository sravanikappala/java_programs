interface payment {
    void pay(double amt);    
}
interface UPIpayment extends payment{
    void verifyUPI();
}
interface cardpayment extends payment{
    void validcard();
}
class google implements UPIpayment{
    public void verifyUPI(){
        System.out.println("upi is successfully verifyrd");
    }
    public void pay(double amt){
        System.out.println("pay amount "+ amt);
    }
}
class visacard implements cardpayment{
    public void verifycard(){
        System.out.println("successfully verified");
    }
    public void pay(double amt){
        System.out.println("pay amount"+amt);
    }

}
