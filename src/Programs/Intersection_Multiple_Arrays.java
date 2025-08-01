package Programs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Intersection_Multiple_Arrays {

        public List<Integer> intersection(int[][] nums) {
            ArrayList<Integer> arr=new ArrayList<>();
            int[] count=new int[1001];
            for(int[] num : nums){
                HashSet<Integer> set = new HashSet<>();
                for(int i: num){
                    set.add(i);
                    System.out.println(" set add ele " + i);
                }
                for(int i : set){
                    count[i]++;
                    System.out.println("Count"+count[i]);
                }
            }
            for(int i=0; i<count.length; i++){
                if(count[i]==nums.length){
                    arr.add(i);
                    System.out.println(arr);
                }
            }
            return arr;
        }


        public static void main(String[] args) {
            int nums[][] = {
                    {3,1,2,4,5},
                    {1,2,3,4},
                    {3,4,5,6}
            };
            Intersection_Multiple_Arrays a=new Intersection_Multiple_Arrays();
            System.out.println(a.intersection(nums));
        }

    }


