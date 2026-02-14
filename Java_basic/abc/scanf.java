package abc;
import java.util.Scanner;
public class scanf {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num = sc.nextInt();
		System.out.printf("Entered element:%d",num);
		sc.close();
	}
}
