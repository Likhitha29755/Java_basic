package abc;
public class PairSwap {
	static { //static block
		System.out.println("Static Block:");
	}
	static void odd(int n) { //static keyword
		if(n>10)
			return;
		System.out.print((n+1)+" ");
		even(n+1);
	}
	static void even(int n) {
		if(n>10) return;
		System.out.print((n-1)+" ");
		odd(n+1);
	}
	public static void main(String[] args) {
		odd(1);
	}
}
/*use indirect recursion 
input=1 2 3 4 5 6 7 8 9 10
output=2 1 4 3 6 5 8 7 10 9 

if odd-> add 1
if even->subtract 1
*/