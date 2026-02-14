package abc;
public class kaprekarNumber {
	public static void main(String[] args) {
		int n=45;
		if(n==1) {
			System.out.println("kaprekar");
		}
		else {
			int sq=n*n;
			int div=1;
			boolean iskaprekar=false;
			while(div<sq) {
				int r=sq%div;
				int l=sq/div;
				if(r>0 &&(l=r)==n) {
					iskaprekar=true;
					break;
				}
				div*=10;
		    }
	    }
    }
}
