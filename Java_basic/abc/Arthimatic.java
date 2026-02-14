package abc;
import java.util.Scanner;
public class Arthimatic {
	static int divide(int a, int b) throws ArithmeticException{
		if(b==0) {
			throw new ArithmeticException("Division by zero is not allowed"); 
		}
		return a/b;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter numerator: ");
		int a = sc.nextInt();
		System.out.println("Enter denominator: ");
		int b = sc.nextInt();
		
		try {
			int result = divide(a,b);
			System.out.println("Result: "+result);
		} catch(ArithmeticException e) {
			System.out.println("Caught Exception: "+e.getMessage());
		} finally {
			System.out.println("Exception completed:");
		}
		sc.close();
	}
}
