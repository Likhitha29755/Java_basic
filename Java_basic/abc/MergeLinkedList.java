package abc;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.ListIterator;

public class MergeLinkedList {
	public static void main(String[] args) {
		LinkedList<Integer> list1=new LinkedList<>(Arrays.asList(1,2,3));
		LinkedList<Integer> list2=new LinkedList<>(Arrays.asList(4,5,6));
		
		list1.addAll(list2);
		
		System.out.println("merged LinkedList: "+list1);
		
		ListIterator<Integer> itr=list1.listIterator();
		
		System.out.println("Forward Traversal: ");
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		System.out.println("Backward Traversal: ");
		while(itr.hasPrevious()) {
			System.out.println(itr.previous());
		}
	}
}
