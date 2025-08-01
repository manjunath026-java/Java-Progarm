package dpProgram;

public class JumpFrogKdistance {
        public int frogJump(int[] heights, int k) {
            int n = heights.length;
            int[] dp = new int[n];
            dp[0] = 0;

            for (int i = 1; i < n; i++) {
                int minStep = Integer.MAX_VALUE;
                for (int j = 1; j <= k; j++) {
                    if (i - j >= 0) {
                        int jump = dp[i - j] + Math.abs(heights[i] - heights[i - j]);
                        System.out.println(dp[i-1]);
                        minStep = Math.min(minStep, jump);
                    }
                }
                dp[i] = minStep;
            }

            return dp[n - 1];
        }

    public static void main(String[] args) {
        int heights[]={10, 5, 20, 0, 15};
        int k=2;
        JumpFrogKdistance j=new JumpFrogKdistance();
        System.out.println(j.frogJump(heights,k));
    }
    }


