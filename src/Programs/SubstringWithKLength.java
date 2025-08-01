// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class Solution {
    public ArrayList<Integer> maxOfSubarrays(int arr[], int k) {
        // code here
        int n=arr.length;
        ArrayList<Integer> res = new ArrayList<>();
        for(int i=0;i<=n-k;i++){
            int max=arr[i];
            System.out.println(n);

            for(int j=i;j<k+i;j++){
                max=Math.max(max,arr[j]);
                System.out.println(max);
            }
            res.add(max);
        }
        return res;
    }
}


class Main {
    public static void main(String[] args) {
        int arr[]={1,2,3,1,4,5,2,3,6};
        int k=3;
        Solution sol=new Solution();
        sol.maxOfSubarrays(arr,k);
        System.out.println(sol.maxOfSubarrays(arr,k));
    }
}