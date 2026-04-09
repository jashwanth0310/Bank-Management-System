import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class WithDrawal extends JFrame implements ActionListener{

    JButton withdraw, back;
    JTextField amount;
    String pinnumber;

    WithDrawal(String pinnumber) {
        this.pinnumber = pinnumber;

        ImageIcon i1 = new ImageIcon("icons/atm.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to Withdraw");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(190, 300, 500, 20);
        image.add(text);

        amount = new JTextField();
        amount.setBounds(190, 350, 295, 30);
        amount.setFont(new Font("Raleway", Font.BOLD, 22));
        amount.setBackground(Color.WHITE);
        amount.setForeground(Color.BLACK);
        image.add(amount);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(355, 485, 150, 30);
        withdraw.setBackground(Color.WHITE);
        withdraw.setForeground(Color.BLACK);
        withdraw.addActionListener(this);
        image.add(withdraw);

        back = new JButton("Back");
        back.setBounds(170, 485, 150, 30);
        back.setBackground(Color.WHITE);
        back.setForeground(Color.BLACK);
        back.addActionListener(this);
        image.add(back);

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setLocation(300, 0);
        setSize(900, 900);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == withdraw){

            String number = amount.getText();

            int balance = 0;
            try {
                Conn c =new Conn();
                    String query = "select * from bank where pin = '"+pinnumber+"'";
                    ResultSet rs = c.s.executeQuery(query);
                    
                    while (rs.next()) { 
                        if(rs.getString("type").equals("Deposite")){
                            balance += Integer.parseInt(rs.getString("amount"));
                        }else{
                            balance -= Integer.parseInt(rs.getString("amount"));
                        }
                    }
            } catch (Exception e) {
                System.out.println(e);
            }

            if(Integer.parseInt(number)>balance){
                JOptionPane.showMessageDialog(null, "Insufficient balance");
                return;
            }

            Date date = new Date();
            if(number.equals("")){
                JOptionPane.showMessageDialog(null, "Amount cannot be zero");
            }else{
                try {
                    Conn c = new Conn();
                    String query = "insert into bank values('"+pinnumber+"', '"+date+"', 'Withdrawal', '"+number+"')";
                    c.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, "Rs."+number+" Withdrawal Successfully");
                    setVisible(false);
                    new Transactions(pinnumber).setVisible(true);
                } catch (Exception e) {
                    System.out.println(e);
                    JOptionPane.showMessageDialog(null, "Rs."+number+" Withdrawal Unsuccessful");
                }
            }

        }else if(ae.getSource() == back){
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new WithDrawal("");
    }
}