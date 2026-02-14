//create a ArrayList of integer , add 10 elements in that ,use .add to enter the element  and store, reverse the element that is greater than 7.  
package abc;
import java.util.ArrayList;
//import java.util.Collections;

public class Problem1 {
	public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        for(int i=1;i<=10;i++) {
        	numbers.add(i);
        }
        
        for(int i=0;i<numbers.size();i++){
            if(numbers.get(i) > 7){
                numbers.remove(i);
                i--;
            }
        }
        /*
        // Step 4: Reverse those elements
        Collections.reverse(greaterThan7);

        // Step 5: Put them back in original list
        int index = 0;

        for(int i = 0; i < list.size(); i++){
            if(list.get(i) > 7){
                list.set(i, greaterThan7.get(index));
                index++;
            }
        }
*/
        System.out.println("Final ArrayList: " + numbers);
    }
}
