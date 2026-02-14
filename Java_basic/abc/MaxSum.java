package abc;
class MaxSum {
    public static void main(String[] args) {
        int arr[] = {2,3, 5, 6, 7, 8};
        int n = 3;
        int sum = 0;
        int maxSum = 0;
        // first window
        for(int i = 0; i < n; i++) {
            sum += arr[i];
        }
        maxSum = sum;

        // slide window
        for(int i = n; i < arr.length; i++) {
            sum = sum + arr[i] - arr[i-n];
            maxSum = Math.max(maxSum, sum);
        }
        System.out.println("Max sum = " + maxSum);
    }
}
