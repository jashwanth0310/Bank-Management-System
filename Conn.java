import java.sql.*;
public class Conn {
    
    Connection c = null;
    Statement s = null;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection({DB_URL}, {DB_USERNAME}, {DB_PASSWORD});
            s = c.createStatement();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
