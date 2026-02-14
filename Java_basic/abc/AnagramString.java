package abc;
import java.util.Arrays;
import java.util.Scanner;

public class AnagramString {
    public static boolean isAnagram(String s1,String s2) {
    	s1=s1.replaceAll("\\s+", "").toLowerCase();
    	s2=s2.replaceAll("\\s+", "").toLowerCase();
    	
    	if(s1.length()!=s2.length()) return false;

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);
        
        return Arrays.equals(arr1, arr2);
    }
    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	
    	System.out.println("Enter string 1: ");
    	String str1=sc.nextLine();
    	System.out.println("Enter string 2: ");
    	String str2=sc.nextLine();
    	
    	if(isAnagram(str1,str2)) {
    		System.out.println("It is an anagram");
    	}else {
    		System.out.println("It is not an anagram");
    	}
    	sc.close();
    }  
}
//listen silent like that