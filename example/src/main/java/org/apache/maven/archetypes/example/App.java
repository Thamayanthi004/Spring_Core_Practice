package org.apache.maven.archetypes.example;
//import org.springframework.context.ApplicationContext;
//import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App 
{
    public static void main( String[] args )
    {
       // System.out.println( "Hello World!" );
      /*  ApplicationContext context =
                new ClassPathXmlApplicationContext("beans.xml");

        Hospital h = (Hospital) context.getBean("hospital1");

        System.out.println(h);*/

        
        ApplicationContext context =
                new AnnotationConfigApplicationContext(StudentConfig.class);

        
        Student s = (Student) context.getBean("st1");
        System.out.println(s);

       
        College c = (College) context.getBean("col1");
        System.out.println(c);
    
 
    }

}