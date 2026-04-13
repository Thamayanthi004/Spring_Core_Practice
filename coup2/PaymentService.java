package coup2;

public class PaymentService {
	  Payment payment;
	    PaymentService(Payment payment) {
	        this.payment = payment;
	    }

	    void makePayment() {
	        payment.pay();
	    }
}
