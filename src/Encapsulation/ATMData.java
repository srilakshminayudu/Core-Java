package Encapsulation;

public class ATMData {
	
	private int atmpin;
	private String username;
	private int amount;
	
	
	public void setpin(int userpin)  //8812
	{
		atmpin = userpin;  //userpin(8812) stores into atmpin
	}
	
	public int getpin()
	{
		return atmpin;
	}
	

}
