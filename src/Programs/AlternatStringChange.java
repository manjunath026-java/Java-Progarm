package Programs;

public class AlternatStringChange {
    public String changeString(String s) {
        StringBuilder res = new StringBuilder();
        boolean upper=true;
        for (int i = 0; i<s.length(); i++){
        char c=s.charAt(i);
            if(Character.isLetter(c)){
                if(upper){
                    res.append(Character.toUpperCase(c));
                }else{
                    res.append(Character.toLowerCase(c));
                }
                upper = !upper;

            }


        }
        return res.toString();
    }

    public static void main(String[] args) {
        String s="MaNjUNATH";
        AlternatStringChange al=new AlternatStringChange();
        System.out.println(al.changeString(s));
    }
}
