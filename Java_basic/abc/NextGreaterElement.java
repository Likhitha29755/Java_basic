package abc;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

public class NextGreaterElement {
	public static int[] nextGreater(int[] nums) {
		int[] result = new int[nums.length];
		Stack<Integer> stack = new Stack<>();
		for(int i=0;i<nums.length;i++) {
			while(!stack.isEmpty()&& nums[i]>nums[stack.peek()]) {
				result[stack.pop()]=nums[i];
			}
			stack.push(i);
		}
		while(!stack.isEmpty()) {
			result[stack.pop()]=-1;
		}
		return result;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array: ");
		int n=sc.nextInt();
		int[] nums=new int[n];
		
		System.out.println("Enter"+n+"elements: ");
		for(int i=0;i<n;i++) {
			nums[i]=sc.nextInt();
		}
		int[] res=nextGreater(nums);
		System.out.println(Arrays.toString(res));
	}
}
