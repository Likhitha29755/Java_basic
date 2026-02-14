package abc;
/* using brute force method
public class SlidingWindowPQ {
    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 7, 6, 8};
        int k =3;
        for (int i=0;i<=arr.length-k;i++) {
            int max=arr[i];
            for (int j=i;j<i+k;j++) {
                if (arr[j]>max)
                    max=arr[j];
            }
            System.out.print(max + " ");
        }
    }
}
*/

import java.util.*;

public class SlidingWindowPQ {
	public static List<Integer> maxSlidingWindow(int[] nums,int k){
		int n=nums.length;
		List<Integer> result= new ArrayList<>();
		PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
		
		for(int i=0;i<n;i++) {
			pq.offer(nums[i]);
			if(i>=k-1) {
				result.add(pq.peek());
				pq.remove(nums[i-k+1]);
			}
		}
		return result;
	}
    public static void main(String[] args) {
        int[] nums = {1, 3, -1, -3, 5, 7, 6, 8};
        int k = 3;

        List<Integer> result= maxSlidingWindow(nums,k);
            System.out.print(result);
    }
}
