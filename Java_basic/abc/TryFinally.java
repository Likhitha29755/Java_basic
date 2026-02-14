package abc;

public class TryFinally {
	public static void main(String[] args) {
		try {
			try {
				System.out.println("Inside try block");
				throw new ArithmeticException("Exception from try block");
			} finally {
				System.out.println("Inside finally block");
				throw new ArithmeticException("Exception from finally block");
			}
		} catch (Exception e) {
			System.out.println("caught exception: " + e);
		}
	}
}
