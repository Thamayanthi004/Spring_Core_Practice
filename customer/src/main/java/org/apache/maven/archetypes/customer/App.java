package org.apache.maven.archetypes.customer;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App 
{
    public static void main( String[] args )
    {
       // System.out.println( "Hello World!" );
    	   ApplicationContext context =
                   new ClassPathXmlApplicationContext("beans.xml");

           Order order = (Order) context.getBean("order");
           order.placeOrder();
    }
}
