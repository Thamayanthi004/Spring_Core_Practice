package org.apache.maven.archetypes.customer;

public class UPI implements Payment {

    public void pay() {
        System.out.println("Payment done using UPI");
    }
}

