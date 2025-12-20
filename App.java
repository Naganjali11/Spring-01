package com.codegnan;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.codegnan.beans.Employee;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        /*BeanFactory factory=new XmlBeanFactory(new ClassPathResource("spring.xml"));
        Employee emp=(Employee)factory.getBean("employee");
        emp.displayDetails();*/
    	/*ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");
    	Employee employee=(Employee)context.getBean("employee");
    	employee.displayDetails();*/
    	ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");
    	Employee employee=(Employee)context.getBean(Employee.class);
    	employee.displayDetails();
    	
    }
}
