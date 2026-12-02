import DBCONNECTION.DBConnect;

class Main{
    public static void main(String[] args) {
        try {
            //DBConnect dbc=new DBConnect();
            DBConnect.DBC();
            //dbc.DBC();
        } catch (Exception e) {
            System.out.println("Error.........");
        }
    }
}