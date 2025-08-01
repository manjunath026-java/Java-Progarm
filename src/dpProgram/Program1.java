package dpProgram;

public class Program1 {
    public int steps(int n){
        if(n<=1){
            return 1;
        }
        int[] dp=new int[n+1];
        dp[0]=1;
        dp[1]=1;
        for(int i=2; i<=n; i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }

    public static void main(String[] args) {
        Program1 p=new Program1();
        System.out.println(p.steps(5));
    }
}
