package Superimp;

public class Son extends Father {
	
	public Son()
	{
		super();
		System.out.println("Hai I am Default constructor in Son class");
		//super();
	}
	
	
	Son(String J)
	{
		//super();
		this();
		System.out.println("Hai I am parametarised constructor");
	}
	
	
	public static void main(String[] args) {
		new Son("Data");
	
	}


	public void home() {
		// TODO Auto-generated method stub
		
	}

}
