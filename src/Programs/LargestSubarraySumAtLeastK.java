package Programs;

public class LargestSubarraySumAtLeastK {

    public static int maxSumWithAtLeastK(int[] a, int k) {
        int n = a.length;

        // Step 1: Kadane's to find max subarray sum ending at each index
        int[] maxSumEndingHere = new int[n];
        int currMax = a[0];
        maxSumEndingHere[0] = currMax;

        for (int i = 1; i < n; i++) {
            currMax = Math.max(a[i], currMax + a[i]);
            maxSumEndingHere[i] = currMax;
        }

        // Step 2: Use sliding window of size k
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += a[i];
        }
        System.out.println(sum);

        int result = sum;

        for (int i = k; i < n; i++) {
            sum += a[i] - a[i - k];
            System.out.println(sum);
            result = Math.max(result, sum);
            System.out.println(result);
            // Include previous best sum ending before current window
            result = Math.max(result, sum + maxSumEndingHere[i - k]);
            System.out.println(result);
        }

        return result;
    }

    // Test
    public static void main(String[] args) {
//        System.out.println(maxSumWithAtLeastK(new int[]{1, -2, 2, -3}, 2)); // Output: 1
         System.out.println(maxSumWithAtLeastK(new int[]{1, 1, 1, 1, 1, 1}, 2)); // Output: 6
    }
}
