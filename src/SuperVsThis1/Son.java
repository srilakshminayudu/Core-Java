package SuperVsThis1;

public class Son extends Father {
	
	Son()
	{
		super();
		System.out.println("Hai I am Default constructor in Son class");
		//super();
	}
	
	
	
	void Queen()
	{
		//super();     //constructor call must be the first statement in a constructor
	}

	public static void main(String[] args) {
		new Son();
	
	}

}
