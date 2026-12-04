package Payments;




public class Main {

    public static void main(String[] args){
        Upi upi = new Upi();
        Card card = new Card();

        upi.pay(234);
        card.pay(2345);
    }

}

