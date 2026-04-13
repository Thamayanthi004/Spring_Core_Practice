package org.apache.maven.archetypes.food_app;

public class Orders {
	    private int orderId;
	    private String customerName;
	    private Food food;

	    public Orders() {}

	    public void setOrderId(int orderId) {
	        this.orderId = orderId;
	    }

	    public void setCustomerName(String customerName) {
	        this.customerName = customerName;
	    }

	    public void setFood(Food food) {
	        this.food = food;
	    }

	    public String toString() {
	        return "Order [orderId=" + orderId + ", customerName=" + customerName + ", " + food + "]";
	    }
	}

