package abc;
class parent{
	void show() {
		System.out.println("parent method");
	}
}
class child extends parent{
	@Override
	void show() {
		System.out.println("child method");
	}
}
class child1 extends child{
	@Override
	void show() {
		System.out.println("child1 class method");
	}
}
public class methodOverriding {
	public static void main(String[] args) {
    	parent ob=new child();
    	ob.show();
    	
    	parent ob1=new child1();
    	ob1.show();
    }
}