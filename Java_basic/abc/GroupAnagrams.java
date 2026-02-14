package abc;
import java.util.*;

public class GroupAnagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of words: ");
        int n = sc.nextInt();

        String[] strs = new String[n];

        System.out.println("Enter words:");
        for (int i = 0; i < n; i++) {
            strs[i] = sc.next();
        }
        HashMap<String, List<String>> map = new HashMap<>();

        for (String w: strs) {
            char[] arr = w.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(w);
        }
        System.out.println("\nGrouped Anagrams:");

        for (List<String> group : map.values()) {
            System.out.println(group);
        }

        sc.close();
    }
}
