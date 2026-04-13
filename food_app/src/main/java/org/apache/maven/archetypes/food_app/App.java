package org.apache.maven.archetypes.food_app;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Orders o = (Orders) context.getBean("order1");

        System.out.println(o);
    }
}
