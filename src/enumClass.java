enum Status{
//objects store like that
    Running, Failed, Pending, Success;
}
public class enumClass{
    public static void main(String[] args) {
//        int i=5;
//        Status[] a=Status.values();
//        for(Status s: a){
//            System.out.println(s+" : "+s.ordinal());
//

        Status s=Status.Pending;
        switch(s){
            case Running:
                System.out.println("Good");
                break;
            case Failed:
                System.out.println("please again");
                break;
            case Pending:
                System.out.println("try again");
                break;
            default:
                System.out.println("congratulation");
        }
    }
}