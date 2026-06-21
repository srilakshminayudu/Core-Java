package SuperVsThis;

public class Son extends Father {
	
	Son()
	{
		System.out.println("Hai I am default comstructor");
		System.out.println("In constructor , K value is : " +super.K);
		super.running();
	}
	
	
	void Queen()
	{
		super.running();
		System.out.println("Hai I am Non-static method - Queen");
		System.out.println("In Method , K value is : " +super.K);
	}

	public static void main(String[] args) {
		Son V = new Son();
		System.out.println("------------------------------------------------");
		V.Queen();
	}

}
