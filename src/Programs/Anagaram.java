package Programs;

import java.util.Arrays;

public class Anagaram {
    public static void main(String[] args) {
        String a="listen";
        String b="silent";
        char[] aa=a.toCharArray();
       char[] bb=b.toCharArray();
        Arrays.sort(aa);
        Arrays.sort(bb);
        if(Arrays.equals(aa,bb)){
            System.out.println("anagram");;
        }else{
            System.out.println("not anagram");
        }
    }
}
