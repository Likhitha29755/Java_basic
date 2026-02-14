package abc;

class Engine{
	String type;
	Engine(String type){
		this.type=type;
	}
}

class Car{
	Engine engine;
	Car(String engineType){
		this.engine=new Engine(engineType);
	}
	void showDetails() {
		System.out.println("car has engine: "+engine.type);
	}
}

class Nexon {
	Car car;
	String modelName;
	Nexon(String engineType){
		this.modelName="Tata Nexon";
		this.car= new Car(engineType);
	}
	void showModelDetails() {
		System.out.println(modelName+" with engine: "+car.engine.type);
	}
}
public class Composition {
	public static void main(String[] args) {
		Nexon n= new Nexon("Turbo Petrol");
		n.showModelDetails();
	}
}
