package Programs;

public class ReverseString {
    public static void  main(String[] args) {
        String a = "madam";
        String rev = "";
        for (int i = a.length() - 1; i >= 0; i--) {
            rev += a.charAt(i);
        }
        System.out.println(rev);
        if(rev.equals(a)){
            System.out.println("palindrome");
        }else{
            System.out.println("not palindrome");
        }
    }
}
