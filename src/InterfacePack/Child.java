package InterfacePack;

public class Child implements Interface1, Interface2,Interface3{

	public static void main(String[] args) {
		Child C = new Child();
		C.m1();
		C.m2();
		C.m3();

	}

	
	public void m1() {
		System.out.println("Hai I am M1 method from interface1 implemented in concrete class");
		
	}


	
	public void m2() {
		System.out.println("Hai I am M2 method from interface2 implemented in concrete class");
		
		
	}


	
	public void m3() {
		System.out.println("Hai I am M3 method from interface3 implemented in concrete class");
		
		
	}

}
