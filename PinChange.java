
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

public class PinChange extends JFrame implements ActionListener{

    JButton change, back;
    JPasswordField newpin, repin;
    String pinnumber;

    PinChange(String pinnumber) {
        this.pinnumber = pinnumber;

        ImageIcon i1 = new ImageIcon("icons/atm.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("CHANGE YOUR PIN");
        text.setBounds(260, 300, 400, 30);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);

        JLabel pintext = new JLabel("New Pin");
        pintext.setBounds(220, 350, 150, 30);
        pintext.setForeground(Color.WHITE);
        pintext.setFont(new Font("System", Font.BOLD, 16));
        image.add(pintext);

        newpin = new JPasswordField();
        newpin.setBounds(350, 350, 150, 30);
        newpin.setFont(new Font("System", Font.BOLD, 22));
        newpin.setBackground(Color.WHITE);
        image.add(newpin);

        JLabel repintext = new JLabel("Re-Enter New Pin");
        repintext.setBounds(180, 400, 150, 30);
        repintext.setForeground(Color.WHITE);
        repintext.setFont(new Font("System", Font.BOLD, 16));
        image.add(repintext);

        repin = new JPasswordField();
        repin.setBounds(350, 400, 150, 30);
        repin.setFont(new Font("System", Font.BOLD, 22));
        repin.setBackground(Color.WHITE);
        image.add(repin);

        change = new JButton("CHANGE");
        change.setBounds(350, 500, 150, 30);
        change.addActionListener(this);
        change.setBackground(Color.WHITE);
        change.setForeground(Color.BLACK);
        image.add(change);

        back = new JButton("BACK");
        back.setBounds(170, 500, 150, 30);
        back.addActionListener(this);
        back.setBackground(Color.WHITE);
        back.setForeground(Color.BLACK);
        image.add(back);

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == back){
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }else if(ae.getSource() == change){
            String npin = newpin.getText();
            String rpin = repin.getText();
            if(!npin.equals(rpin)){
                JOptionPane.showMessageDialog(null, "Entered Pin doesnot match");
                return;
            }
            if(rpin.equals("") || npin.equals("")){
                JOptionPane.showMessageDialog(null, "Please Enter Pin");
                return;
            }

            try {

                Conn c = new Conn();
                String query1 = "update bank set pin = '"+npin+"' where pin = '"+pinnumber+"'";
                String query2 = "update login set pin = '"+npin+"' where pin = '"+pinnumber+"'";
                String query3 = "update signupthree set pin_no = '"+npin+"' where pin_no = '"+pinnumber+"'";

                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);
                c.s.executeUpdate(query3);

                JOptionPane.showMessageDialog(null, "Pin Changed Successfully");
                setVisible(false);
                new Transactions(npin).setVisible(true);

            } catch (Exception e) {
                System.out.println(e);
            }

        }
    }

    public static void main(String[] args) {
        new PinChange("");
    }
}