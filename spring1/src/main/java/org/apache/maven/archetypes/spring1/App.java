package org.apache.maven.archetypes.spring1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App {
    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("beans.xml");

       /* Employee e1 = (Employee) context.getBean("emp1");

        System.out.println(e1);*/

        Department dept1 = (Department) context.getBean("dept1");

        System.out.println(dept1.toString());

        Employee e1 = dept1.getEmpobj();
        System.out.println(e1.toString());
    }
}