package org.apache.maven.archetypes.customer;

public class Order {
	private Payment payment;
    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void placeOrder() {
        System.out.println("Order placed successfully!");
        payment.pay();
    }
}
