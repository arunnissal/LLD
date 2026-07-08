

public class DBConnection {
    static public DBConnection connection;
    public DBConnection(String st){
        System.out.println(st);
    }

    static synchronized DBConnection getConnection(String name) {
        if(connection!=null){
            connection=new DBConnection(name);
        }
        //connection=new DBConnection(name);
    }
    
}
