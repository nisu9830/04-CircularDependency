package in.ashokit.bean;

public class ServiceB {
	
	ServiceA serviceA;
	
	public ServiceB() {
		System.out.println("ServiceB :: no-argument constructor");
	}

	public void setServiceA(ServiceA serviceA) {
		System.out.println("ServiceB :: setter method");
		this.serviceA = serviceA;
	}
	
	/*
	public ServiceB(ServiceA serviceA) {
		this.serviceA = serviceA;
	}
	*/
	
	public void m2() {
		System.out.println("ServiceB :: m2()");
	}

}
