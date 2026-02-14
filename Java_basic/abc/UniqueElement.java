package abc;
import java.util.*;
public class UniqueElement {
    public static void main(String[] args) {
        System.out.println("Enter size of array:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements of array:");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr){
            set.add(num);
        }
        System.out.println("Unique elements are: " + Arrays.toString(set.toArray()));
        sc.close();
    }
    
}
