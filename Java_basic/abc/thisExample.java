package abc;

public class thisExample {
	String name;
	int runs;
	
	thisExample(String name,int runs){
		this.name=name;
		this.runs=runs;
	}
	void show() {
		System.out.println("Name: "+name+",Runs: "+runs);
	}
	public static void main(String[] args) {
		thisExample rohit=new thisExample("rohit",264);
		thisExample virat=new thisExample("virat",264);
		rohit.show();
		virat.show();
	}
}
