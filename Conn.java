import java.sql.*;
public class Conn {
    
    Connection c = null;
    Statement s = null;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem", "root", "Jashwanth@07");
            s = c.createStatement();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}