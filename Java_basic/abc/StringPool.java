package abc;

public class StringPool {
	public static void main(String[] args) {
		String s1="GSSS";
		String s2="GSSS";
		String s3=new String("GSSS");
		String s4=new String("GSSS");
		
		System.out.println("s1==s2 : "+(s1==s2));
		System.out.println((s1==s3));
		System.out.println(s1.equals(s3));
		System.out.println(s1.equals(s2));
		System.out.println((s4==s3));
		
	}
}
