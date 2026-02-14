package a.b.c;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext ac=new ClassPathXmlApplicationContext("a/b/c/hello.xml");
        Employee employee=ac.getBean("e1",Employee.class);
        System.out.println(employee);
        
    }
}
