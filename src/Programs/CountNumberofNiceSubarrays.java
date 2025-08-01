//package Programs;
//
//public class CountNumberofNiceSubarrays {
//    public static int numberOfSubs(int[] nums, int k) {
//        int count = 0;
//        for (int i = 0; i < nums.length; i++) {
//            if (nums[i] % 2 == 1) {
//                count++;
//            }
//            if (count >= k) {
//                int left = 0;
//                int currCount = 0;
//                int res = 1;
//                for (int j = i; j >= 0; j--) {
//                    if (nums[j] % 2 == 1) {
//                        currCount++;
//                    }
//                    if (currCount == k) {
//                        res = res * (i - j + 1);
//                    }
//
//
//                }
//            }
//        }
//    }
//
//
//
//
//
//
