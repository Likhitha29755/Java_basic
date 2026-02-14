package abc;

public class Inheritance {
	void team() {
		System.out.println("Avengers");
	}
}
class IronMan1 extends Inheritance{
	void hero() {
		System.out.println("Iron Man");
	}
}
class TonyStark extends IronMan{
	void identity() {
		System.out.println("Tony Stark");
	}
	public static void main(String[] args) {
		TonyStark ob= new TonyStark();
		ob.team();
		ob.hero();
		ob.identity();
	}
}