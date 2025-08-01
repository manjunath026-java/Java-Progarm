package DesginPattern;
//Eager INSTA

public class DBConnection {
private static DBConnection canObj=new DBConnection();
private DBConnection(){
    System.out.println("Sigale instance created");
}
public static DBConnection getInstance(){
    return canObj;
}
public void doSomthing(){
    System.out.println("Doing somthin instalization");
}

    public static void main(String[] args) {
        DBConnection con=DBConnection.getInstance();
        con.doSomthing();
        con.doSomthing();

    }
}
