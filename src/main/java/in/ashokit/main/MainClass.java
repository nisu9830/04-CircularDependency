package in.ashokit.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.ashokit.bean.ServiceA;

public class MainClass {

	public static void main(String[] args) {

		ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
		
		ServiceA  serviceA = ctx.getBean(ServiceA.class);
		
		serviceA.m1();
		
	}

}
