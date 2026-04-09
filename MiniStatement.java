
import java.awt.Color;
import java.sql.ResultSet;
import javax.swing.*;

public class MiniStatement extends JFrame{

    String pinnumber;

    MiniStatement(String pinnumber) {
        this.pinnumber = pinnumber;

        JLabel mini = new JLabel();
        mini.setBounds(20, 140, 400, 350);
        add(mini);

        JLabel bank = new JLabel("Indian Bank");
        bank.setBounds(150, 20, 100, 20);
        add(bank);

        JLabel card = new JLabel();
        card.setBounds(20, 80, 300, 20);
        add(card);

        int balance_amt=0;
        try {
            Conn c =new Conn();
                String query = "select * from bank where pin = '"+pinnumber+"'";
                ResultSet rs = c.s.executeQuery(query);
                
                while (rs.next()) { 
                    if(rs.getString("type").equals("Deposite")){
                        balance_amt += Integer.parseInt(rs.getString("amount"));
                    }else{
                        balance_amt -= Integer.parseInt(rs.getString("amount"));
                    }
                }
        } catch (Exception e) {
            System.out.println(e);
        }

        JLabel balance = new JLabel();
        balance.setBounds(20, 500, 400, 30);
        balance.setText("Your Current Account Balance : Rs." + balance_amt);
        add(balance);

        try {
            Conn c =new Conn();
            ResultSet rs = c.s.executeQuery("select * from login where pin = '"+pinnumber+"'");
            while (rs.next()) { 
                card.setText("Card Number : "+rs.getString("card_no").substring(0, 4) + "-XXXX-XXXX-" + rs.getString("card_no").substring(12));
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
            while (rs.next()) { 
                mini.setText(mini.getText() + "<html>" + rs.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("type") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("amount") + "<br><br><html>");
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        setTitle("Mini Statement");
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setSize(400, 600);
        setLocation(20, 20);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MiniStatement("");
    }
}