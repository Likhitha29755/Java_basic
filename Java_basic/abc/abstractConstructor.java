package abc;

abstract class Superhuman{
	String name;
	String power;
	Superhuman(String name,String power){
		this.name=name;
		this.power=power;
	}
	abstract void attack();
	
	void showInfo() {
		System.out.println("Hero: "+name+", poer: "+power);
	}
}
class Thor extends Superhuman{
	Thor(String name,String power){
		super(name,power);
	}
	@Override
	void attack() {
		System.out.println(name+" attacks with mjolnir! ");
	}
}
class wonderWoman extends Superhuman{
	wonderWoman(String name,String power){
		super(name,power);
	}
	@Override
	void attack() {
		System.out.println(name+" attack! ");
	}
}

public class abstractConstructor {
	public static void main(String[] args) {
		Superhuman h1=new Thor("Thor","Thunder");
		Superhuman h2=new wonderWoman("Wondar Woman","Strength");
		
		h1.showInfo();
		h1.attack();
		
		h2.showInfo();
		h2.attack();
	}
}
