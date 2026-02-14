package abc;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import java.util.List;
public class SetDifference {
	public static void main(String[] args) {
		List<Integer> num=Arrays.asList(40,10,20,30,10,40,50);
		
		HashSet<Integer> hashset=new HashSet<>(num);
		LinkedHashSet<Integer> linkedHashSet= new LinkedHashSet(num);
		TreeSet<Integer> treeSet= new TreeSet<>(num);
		
		System.out.println("Hash set: "+hashset);
		System.out.println("LinkedHashSet: "+linkedHashSet);
		System.out.println("TreeSet: "+treeSet);

	}
}
