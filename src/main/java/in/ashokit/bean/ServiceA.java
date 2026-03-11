package in.ashokit.bean;

public class ServiceA {
	
	ServiceB  serviceB;
    /*
	public void setServiceB(ServiceB serviceB) {
		this.serviceB = serviceB;
	}
	*/
	
	
	public ServiceA(ServiceB serviceB) {
		System.out.println("ServiceA :: parameterized constructor");
		this.serviceB = serviceB;
	}
	
	public void m1() {
		System.out.println("ServiceA :: m1()");
		serviceB.m2();
	}
}
