//A string which contains all the unique characters .
//example s1=programming it is not a Isogram , s2=Machine it is an Isogram.
package abc;

import java.util.HashSet;
import java.util.Scanner;

public class IsogramString {
  public static boolean isIsogram(String s){
	  s=s.toLowerCase();
      HashSet<Character> set = new HashSet<>();
      
      for(char c:s.toCharArray()){
          if(set.contains(c)){
        	  return false;
          }
          set.add(c);
      }
      return true;
  }
  public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      
      System.out.println("Enter a string:");
      String str = sc.nextLine().toLowerCase();
      
      if(isIsogram(str)){
          System.out.println("It is an isogram.");
      }
      else{
          System.out.println("It is not an isogram.");
      }
      sc.close();
  }
}