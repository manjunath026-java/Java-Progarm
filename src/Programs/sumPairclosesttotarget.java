package Programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class sumPairclosesttotarget {
public static List<Integer> Sum_Pair_closest(int [] arr, int target) {

            Arrays.sort(arr);
            int left=0;
            int right=arr.length-1;
            int minDiff=Integer.MAX_VALUE;
            int maxAbsDiff=Integer.MAX_VALUE;
            List<Integer> al=new ArrayList<>();
            while(left<right){
                int a=arr[left];
                int b=arr[right];
                int sum=a+b;
                int currdiff=Math.abs(sum-target);
                int absdiff=Math.abs(a-b);

                if (currdiff < minDiff || (currdiff == minDiff && absdiff > maxAbsDiff)){
                    minDiff=currdiff;
                    maxAbsDiff=absdiff;
                    al=Arrays.asList(a,b);

                }if(sum<target){
                    left++;
                }else{
                    right--;
                }

            }
            return al;
        }




    public void main(String[] args) {
        int[] nums = {5, 2, 7, 1, 4};
        int target = 10;
        sumPairclosesttotarget res=new sumPairclosesttotarget();
        System.out.println(res.Sum_Pair_closest(nums,target));
    }


}
