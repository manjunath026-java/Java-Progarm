package Programs;

import java.util.ArrayList;

class Solution2 {
    public ArrayList<Integer> firstNegInt(int arr[], int k) {
        int start=0;
        int l=0;
        int i=0;
        ArrayList<Integer> a1=new ArrayList<>();
        ArrayList<Integer> a2=new ArrayList<>();
        while(i <arr.length){
            for(int j=i; j<k; j++){

                a1.add(arr[j]);
                if(arr[j]<0){
                    a2.add(arr[j]);
                }
            }
        }
        return a2;

    }

    public static void main(String[] args) {
        Solution2 sol=new Solution2();
        int arr[]={12,-1,-7,8,-15,30,16,28};
        int k=3;
        System.out.println(sol.firstNegInt(arr,k));
    }
}



