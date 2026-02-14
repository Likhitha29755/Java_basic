package abc;

import java.util.ArrayList;

public class MixedArrayList {
	public static void main(String[] args) {
		ArrayList<Object> list =new ArrayList<>();
		list.add(42);
		list.add("String");
		list.add(3.14);
		list.add(true);
		list.add('A');
		
		System.out.println(list);
	}
}
