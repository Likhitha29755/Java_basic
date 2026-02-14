package abc;

public class PangramString {
    public static void main(String[] args) {
        String str = "park my box with five dozen lequor jugs and chart";
        str = str.toLowerCase();
        boolean[] pre = new boolean[26];

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                pre[ch - 'a'] = true;
            }
        }
        boolean isPangram = true;
        for (boolean b : pre) {
            if (!b) {
                isPangram = false;
                break;
            }
        }

        if (isPangram)
            System.out.println("It is a Pangram");
        else
            System.out.println("It is NOT a Pangram");
    }
}
/*  
     OR 
     
import java.util.*;

class PangramString {
    public static void main(String[] args) {

        String str = "The quick brown fox jumps over the lazy dog";
        str = str.toLowerCase();

        Set<Character> set = new HashSet<>();

        for (char c : str.toCharArray()) {
            if (c >= 'a' && c <= 'z')
                set.add(c);
        }

        if (set.size() == 26)
            System.out.println("Pangram");
        else
            System.out.println("Not Pangram");
    }
}
*/