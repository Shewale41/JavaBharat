package Payments;

interface PaymentService {
    void pay(double amount);
}

class Upi implements PaymentService{
    public void pay(double amount){
        System.out.println("Amount : "+ amount + " is payed by UPI" );
    }
}

class Card implements PaymentService{
    public void pay(double amount){
        System.out.println("Amount : "+ amount + " is payed by Cash" );
    }
}
