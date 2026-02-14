package abc;

public class CatchThrow {
	static void riskyDivide(int a,int b) throws ArithmeticException{
		try {
			int result=a/b;
			System.out.println("Result: "+result);
		} catch (ArithmeticException e) {
			System.out.println("Caught in Method: "+e.getMessage());
			//throw e; //ReThrow an exception by the catch block
		}
	}
	public static void main(String[] args) {
		try {
			riskyDivide(10,0);
		} catch(ArithmeticException e) {
			System.out.println("Caught again in main: "+e.getMessage());
		}
	}
}
