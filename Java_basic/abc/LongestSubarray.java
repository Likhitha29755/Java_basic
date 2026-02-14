package abc;
//OddEvenMax
public class LongestSubarray {
	public static void main(String[] args) {
		int[] arr= {2,3,5,6,7,8,9};
		int count=1;
		int max=0;
		for(int i=1;i<arr.length;i++) {
			if((arr[i]%2==0 && arr[i-1]%2!=0)||(arr[i]%2!=0 && arr[i-1]%2==0)) {
				count++;
				if(count>max) {
					max=count; //max=Math.max(max,count)
				}
			}
			else {
				count=1;
			}
		}
		System.out.println("max length : "+max);
	}
}
