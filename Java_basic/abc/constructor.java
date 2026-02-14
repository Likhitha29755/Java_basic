package abc;
//two same constructor but only once we call in main method
public class constructor {
	String name;
	int run;
	
	constructor(){
		name="Default player";
		run=0;
		System.out.println("Default constructor executed");
	}
	constructor(String name,int run){
		this();
		this.name=name;
		this.run=run;
		System.out.println("Parameterized constructor executed");
	}
	void show() {
		System.out.println("Name: "+name+",Runs: "+run);
	}
	public static void main(String[] args) {
		constructor ob=new constructor("virat",362);
		ob.show();
	}
}
