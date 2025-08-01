package Programs;

import java.util.ArrayList;

class  LongestRepestingString {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int l = 0;
        int maxFreq = 0;
        int maxlen = 0;
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'A']++;
            System.out.println(count);
            maxFreq = Math.max(maxFreq, count[s.charAt(i) - 'A']);
            if ((i - l + 1) - maxFreq > k) {
                count[s.charAt(l) - 'A']--;
                l++;
                System.out.println("l" + l);
            }
            maxlen = Math.max(maxlen, i - l + 1);
            System.out.println("maxlen" + maxlen);


        }
        return maxlen;

    }

    public static void main(String[] args) {
        class Solution {
            public ArrayList<Integer> maxOfSubarrays(int arr[], int k) {
                // code here
                int n = arr.length;
                ArrayList<Integer> res = new ArrayList<>();
                for (int i = 0; i <= n - k; i++) {
                    int max = arr[i];
                    for (int j = i; j < k + i; j++) {
                        max = Math.max(max, arr[j]);
                    }
                    res.add(max);
                }
                return res;
            }
        }
    }
}
