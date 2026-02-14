package abc;
import java.util.Scanner;
public class catalan {
	static int cat(int n) {
		if(n<=0) return 1;
		int res=0;
		for(int i=0;i<n;i++) {
			res+=cat(i)*cat(n-1-i);
		}
		return res;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int terms=sc.nextInt();
		for(int i=0;i<terms;i++) {
			System.out.print(cat(i)+" ");
		}
		sc.close();
	}
}
//using recursion 