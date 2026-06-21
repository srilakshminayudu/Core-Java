package InheritanceCases;

public class Child extends Parent {

	
	void chi()
	{
		System.out.println("Hai I am Chi Method in child class");
	}

	public static void main(String[] args) {
		//Case1
		System.out.println("-------------------case1------------------");
		Child C = new Child();
		C.par();  //valid
		C.chi();  //valid  
		
		//Case2
		System.out.println("-------------------case2------------------");
		Parent P = new Parent();
		P.par();      //valid
		//P.chi();    //invalid
		
		//Case3
	    System.out.println("-------------------case3------------------");
	    Parent A = new Child();
	    A.par();     //valid
	    //A.chi();   //invalid
	    
	    //Case4
	    System.out.println("-------------------case4------------------");
	   // Child B = new parent();  //invalid
	    
		

	}

}

