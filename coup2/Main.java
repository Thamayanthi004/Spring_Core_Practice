package coup2;

public class Main {
public static void main(String[] args) {

        
        PaymentService p1 = new PaymentService(new DebitCard());
        p1.makePayment();

    
        PaymentService p2 = new PaymentService(new CreditCard());
        p2.makePayment();


        PaymentService p3 = new PaymentService(new Cash());
        p3.makePayment();
    }
}
