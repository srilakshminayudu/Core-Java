package Withinheritance;

public class MainBranch {

	public static void main(String[] args) {
		System.out.println("------------Hyder Nagar School----------------------");
		HyderNagarSchool H = new HyderNagarSchool();
		H.stdcount = 902;
		H.address = "Church";
		H.pincode = 500032;
		H.schooldata();
		System.out.println(H.A);
		
		
		System.out.println("------------Chandra Nagar School Data--------------");
		ChandraNagarSchool C = new ChandraNagarSchool();
		C.stdcount = 121;
		C.address = "Post Office";
		C.pincode = 112233;
		C.schooldata();
		System.out.println(C.S);
		System.out.println(C.A);
		
		
		
		
		

	}

}
