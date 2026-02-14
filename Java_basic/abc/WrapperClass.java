package abc;

public class WrapperClass {
	public static void main(String[] args) {
		int primitiveInt=10;
		Integer objectInt=primitiveInt;
		
		Integer wrapperInt=Integer.valueOf(20);
		int unboxedInt=wrapperInt;
		
		System.out.println("Primitive to object: "+objectInt);
		System.out.println("object to Primitive: "+unboxedInt);
	}
}
