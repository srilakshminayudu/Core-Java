package SuperPack2;

public class Calf extends Cow {
	
	String color = "Black";
	
	void animals()
	{
		String color = "Red";
		System.out.println("The Cow Color is : " +super.color);
		System.out.println("The Calf Color is : " +this.color);
		System.out.println("The Rose Color is : " +color);
	}

	public static void main(String[] args) {
		Calf W = new Calf();
		W.animals();

	}

}
