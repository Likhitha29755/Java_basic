package abc;

public class copyConstructor {
	String name;
	int run;
	
	copyConstructor(String name,int run){
		this.name=name;
		this.run=run;
	}
	copyConstructor(copyConstructor other){
		this.name=other.name;
		this.run=other.run;
	}
	void show() {
		System.out.println("Name: "+name+",Runs: "+run);
	}
	public static void main(String[] args) {
		copyConstructor original=new copyConstructor("virat",149);
		copyConstructor copy=new copyConstructor(original);
		
		original.show();
		copy.show();
		
		original.run=200;
		System.out.println("After modifying original:");
		original.show();
		copy.show();
	}

}
