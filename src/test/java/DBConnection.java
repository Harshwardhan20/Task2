import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getDBConnection() throws Exception{
        Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","system","1234");
        return con;
    }
}
