//prime number also know as Sieve of eratostheness
package abc;
import java.util.Arrays;
import java.util.Scanner;
public class SievePrime {
	static void sieve(int n) {
		boolean[] prime=new boolean[n+1];
		Arrays.fill(prime, true);
		prime[0]=false;
		prime[1]=false;
		
		for(int p=2;p*p<=n;p++) {
			if(prime[p]) {
				for(int i=p*p;i<=n;i+=p) {
					prime[i]=false;
				}
			}
		}
		
		for(int i=2;i<=n;i++) {
			if(prime[i]) {
				System.out.println(i+ " ");
			}
		}
	}
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the value of n: ");
		int n = sc.nextInt();
		sieve(n);
		sc.close();
	}
}
