package abc;
interface vehicle1{
	void start();
	default void info() {
		System.out.println("All vehicles can be started.");
	}
}
class car1 implements vehicle1{
	@Override
	public void start() {
		System.out.println("car starts with a key ignition.");
	}
}
class bike1 implements vehicle1{
	@Override
	public void start() {
		System.out.println("bike starts with a kick or button.");
	}
}
public class InterfaceDemo {
	public static void main(String[] args) {
		vehicle1 v1 = new car1();
		vehicle1 v2 = new bike1();
		
		v1.start();
		v1.info();
		
		v2.start();
		v2.info();
	}
}
