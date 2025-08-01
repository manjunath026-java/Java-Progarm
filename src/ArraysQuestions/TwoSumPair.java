package ArraysQuestions;

public class TwoSumPair {
static boolean twoSum(int[] arr, int target){
    int res=0;
    for(int i=0; i<arr.length; i++){
        for(int j=1; j<arr.length; j++){
            if(arr[i]+arr[j]== target){
                return true;
            }

        }
    }
    return false;

}

    public static void main(String[] args) {
        int arr[]={0,-1,2,3,1};
        int target=10;
        if(twoSum(arr,target)){
            System.out.println("true");
        }else{
            System.out.println("false");
        }
    }
}
