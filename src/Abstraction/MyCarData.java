package Abstraction;

public class MyCarData extends CarData {       //discission at 6PM After buying the car

	public static void main(String[] args) {
		MyCarData M = new MyCarData();
		M.tyres();
		M.carname();
		M.fuel();
		M.color();
		

	}


       void carname() {
	       System.out.println("My Car name is BREZZA");
	
       }


        void fuel() {
	      System.out.println("Fuel used for my car is petrol");
        	
       }


        void color() { 
        	System.out.println("My Car Color is Red and Black");
        	
        }

}
