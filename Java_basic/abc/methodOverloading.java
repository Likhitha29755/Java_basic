package abc;
public class methodOverloading {
	public static int add(int a, int b) {
		return a+b;
	}
	public static double add(double a, double b) {
		return a+b;
	}
	public static void main(String[] args) {
		System.out.println("Sum of int:"+add(10,45));
		System.out.println("Sum of double:"+add(10,4.5));
	}
}
