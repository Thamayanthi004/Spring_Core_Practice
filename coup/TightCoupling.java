package coup;
public class TightCoupling {
    public static void main(String[] args) {

        
        Order o1 = new Order(new EmailService());
        o1.placeOrder();

        
        Order o2 = new Order(new SMSService());
        o2.placeOrder();
    }
}
