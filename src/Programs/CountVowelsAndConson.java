package Programs;

public class CountVowelsAndConson {
    public static void main(String[] args) {
        String str="Manju";
        int  vow=0;
        int con=0;
        for(int i=0; i<str.length(); i++){
            if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' || str.charAt(i)=='o' || str.charAt(i)=='u'){
                vow++;
            }else{
                con++;
            }
        }
        System.out.println(vow);
        System.out.println(con);
    }
}
