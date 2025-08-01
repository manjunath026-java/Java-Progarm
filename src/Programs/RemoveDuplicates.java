package Programs;

import java.util.Arrays;

public class RemoveDuplicates {
    public static void main(String[] args) {
        String s = "programming";
        StringBuilder res=new StringBuilder();
        char[] a = s.toCharArray();
        Arrays.sort(a);
for(int i=1; i<a.length; i++) {
    if(a[i]!=a[i -1]) {
        res.append(a[i]);
    }
}
        System.out.println(res.toString());

}}
