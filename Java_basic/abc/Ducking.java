package abc;
//MultiLayerDucking
public class Ducking {
	static void readFile() throws java.io.IOException{
		throw new java.io.IOException("File not found");
	}
	static void processFile() throws java.io.IOException{
		readFile();
	}
	static void startProcess() throws java.io.IOException{
		processFile();
	}
	
	public static void main(String[] args) {
		try {
			startProcess();
		} catch(java.io.IOException e) {
			System.out.println("Caught Exception in main: "+e.getMessage());
		}
	}
}
