package org.apache.maven.archetypes.food_app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean(name = "food1")
    public Food getFood() {
        Food f = new Food();
        f.setFoodName("Pizza");
        f.setCategory("Fast Food");
        f.setPrice(250);
        return f;
    }

    @Bean(name = "order1")
    public Orders getOrder() {
        Orders o = new Orders();
        o.setOrderId(1001);
        o.setCustomerName("Thamayanthi");
        o.setFood(getFood());

        return o;
    }
}