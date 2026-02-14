package abc;

abstract class shape{
	abstract void draw();
	void info() {
		System.out.println("This is a shape");
	}
}
class circle extends shape{
	@Override
	void draw() {
		System.out.println("Drawing Circle");
	}
}
class square extends shape{
	@Override
	void draw() {
		System.out.println("Drawing square");
	}
}
public class abstraction {
	public static void main(String[] args) {
		shape s1=new circle();
		shape s2=new square();
		s1.draw();
		s1.info();
		s2.draw();
		s2.info();
	}
}
