package abc;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class BufferFlush {
	public static void main(String[] args) throws IOException {
		BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("Enter a number: ");
		System.out.flush();
		String input=br.readLine();
		int num =Integer.parseInt(input);
		
		System.out.println("You entered integer: "+num);
	}
}
 	
