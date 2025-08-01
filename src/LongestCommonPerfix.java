import java.sql.Array;

public class LongestCommonPerfix {
    public String longest(String nums[]){
        if( nums==null || nums.length==0){
            return "";
        }
        for(int i=0; i<nums[0].length(); i++){
            char c=nums[0].charAt(i);
            for(int j=1; j<nums.length; j++){
                if(i>=nums[j].length()|| nums[j].charAt(i)!=c){
                    return nums[0].substring(0,i);
                }
            }
        }
     return nums[0];
    }



    public static void main(String[] args) {
        String[] nums={"flower","flow","flight"};
       LongestCommonPerfix ll=new LongestCommonPerfix();
        String result = ll.longest(nums);
        System.out.println(result);
    }
}

