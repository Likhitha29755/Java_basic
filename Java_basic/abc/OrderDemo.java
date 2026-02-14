package abc;

public class OrderDemo {
	int value;
	static {
		System.out.println("SIB");
	}
	{//IIB=Instance initialization block
		value=10;
		System.out.println("IIB "+value);
	}
	OrderDemo(){
		value=20;
		System.out.println("constructor "+value);
	}
	void show() {
		System.out.println("value "+value);
	}
	public static void main(String[] args) {
		System.out.println("main");
		OrderDemo obj1=new OrderDemo();
		obj1.show();
		
		OrderDemo obj2=new OrderDemo();
		obj2.show();
	}
}
