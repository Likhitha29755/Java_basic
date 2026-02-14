package abc;

public class MultiCatchThrow {
	static void riskyOperation(int choice) throws ArithmeticException, ArrayIndexOutOfBoundsException {
		if(choice==1) {
			throw new ArithmeticException("Division by zero simulated"); 
		} else if(choice==2) {
			throw new ArrayIndexOutOfBoundsException("Invalid array index simulated"); 
		}	
	}
	
	public static void main(String[] args) {
		try {
			riskyOperation(1);
		} catch(ArithmeticException | ArrayIndexOutOfBoundsException e) {
			System.out.println("Caught Exception: "+e.getMessage());
		}
	}
}
