package Programs;

public class LogestPali {
    public static void main(String[] args) {
        String s = "babad";
        int maxLen = 1;
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                String sub = s.substring(i, j);
                if (isPalindrome(sub)&& sub.length()>maxLen){
                    result=sub;
                    maxLen=sub.length();
                }
            }
        }
        System.out.println(result);
    }
    private static boolean isPalindrome(String s){
        int left=0;
        int right=s.length()-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
