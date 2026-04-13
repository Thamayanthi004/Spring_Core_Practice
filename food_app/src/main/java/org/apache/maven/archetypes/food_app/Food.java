package org.apache.maven.archetypes.food_app;

public class Food {
	    private String foodName;
	    private String category;   
	    private int price;

	    public Food() {}

	    public void setFoodName(String foodName) {
	        this.foodName = foodName;
	    }

	    public void setCategory(String category) {
	        this.category = category;
	    }

	    public void setPrice(int price) {
	        this.price = price;
	    }

	    public String toString() {
	        return "Food [foodName=" + foodName + ", category=" + category + ", price=" + price + "]";
	    }
	}
