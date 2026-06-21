package SuperPack1;

public class Calf extends Cow {
	
	String calfcolor = "Black";
	
	void animals()
	{
		String rosecolor = "Red";
		System.out.println("The Cow Color is : " +cowcolor);
		System.out.println("The Calf Color is : " +calfcolor);
		System.out.println("The Rose Color is : " +rosecolor);
	}

	public static void main(String[] args) {
		Calf W = new Calf();
		W.animals();

	}

}
