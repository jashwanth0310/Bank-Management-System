import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SignupTwo extends JFrame implements  ActionListener{

    String formno;
    JTextField pan, aadhar;
    JButton next;
    JRadioButton sYes, sNo, eNo, eYes;
    JComboBox religion, category, income, education, occupation;
    
    SignupTwo(String formno) {
        this.formno = formno;
        setLayout(null);
        
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");

        JLabel additionalDetails = new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        additionalDetails.setBounds(290,80, 400, 30);
        add(additionalDetails);

        JLabel religionLabel = new JLabel("Religion:");
        religionLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        religionLabel.setBounds(100,140, 100, 30);
        add(religionLabel);

        String valReligion[] = {"Hindu", "Muslim", "Sikh", "Christian", "Other"};
        religion = new JComboBox<>(valReligion);
        religion.setBounds(300,140, 400, 30);
        religion.setBackground(Color.WHITE);
        add(religion);

        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        categoryLabel.setBounds(100,190, 200, 30);
        add(categoryLabel);

        String valCategory[] = {"General", "OBC", "SC", "ST", "Other"};
        category = new JComboBox<>(valCategory);
        category.setBounds(300, 190, 400, 30);
        category.setBackground(Color.WHITE);
        add(category);

        JLabel incomeLabel = new JLabel("Income:");
        incomeLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        incomeLabel.setBounds(100,240, 200, 30);
        add(incomeLabel);

        String valIncome[] = {"Null", "< 1,50,000", "< 2,50,000", "< 5,00,000", "Upto 10,00,000"};
        income = new JComboBox<>(valIncome);
        income.setBounds(300, 240, 400, 30);
        income.setBackground(Color.WHITE);
        add(income);

        JLabel educational = new JLabel("Educational");
        educational.setFont(new Font("Raleway", Font.BOLD, 20));
        educational.setBounds(100,290, 200, 30);
        add(educational);

        JLabel educational2 = new JLabel("Qualification:");
        educational2.setFont(new Font("Raleway", Font.BOLD, 20));
        educational2.setBounds(100,315, 200, 30);
        add(educational2);

        String valEducation[] = {"Non-Graduate", "Graduate", "Post-Graduate", "Doctarate", "Others"};
        education = new JComboBox<>(valEducation);
        education.setBounds(300, 315, 400, 30);
        education.setBackground(Color.WHITE);
        add(education);

        JLabel occupationLabel = new JLabel("Occupation:");
        occupationLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        occupationLabel.setBounds(100,365, 200, 30);
        add(occupationLabel);

        String valOccupation[] = {"Salaried", "Self-Employed", "Bussiness", "Student", "Retired", "Others"};
        occupation = new JComboBox<>(valOccupation);
        occupation.setBounds(300, 365, 400, 30);
        occupation.setBackground(Color.WHITE);
        add(occupation);

        JLabel panLabel = new JLabel("Pan number:");
        panLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        panLabel.setBounds(100,415, 200, 30);
        add(panLabel);

        pan = new JTextField();
        pan.setFont(new Font("Raleway", Font.BOLD, 14));
        pan.setBounds(300, 415, 400, 30);
        add(pan);

        JLabel aadharLabel = new JLabel("Aadhar number:");
        aadharLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        aadharLabel.setBounds(100,465, 200, 30);
        add(aadharLabel);

        aadhar = new JTextField();
        aadhar.setFont(new Font("Raleway", Font.BOLD, 14));
        aadhar.setBounds(300, 465, 400, 30);
        add(aadhar);

        JLabel seniorLabel = new JLabel("Senior citizen:");
        seniorLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        seniorLabel.setBounds(100,515, 200, 30);
        add(seniorLabel);

        sYes = new JRadioButton("Yes");
        sYes.setBounds(300,515, 100, 30);
        sYes.setBackground(Color.WHITE);
        add(sYes);

        sNo = new JRadioButton("No");
        sNo.setBounds(450,515, 100, 30);
        sNo.setBackground(Color.WHITE);
        add(sNo);

        ButtonGroup senior = new ButtonGroup();
        senior.add(sNo);
        senior.add(sYes);

        JLabel exsisting = new JLabel("Exsisting account:");
        exsisting.setFont(new Font("Raleway", Font.BOLD, 20));
        exsisting.setBounds(100,565, 200, 30);
        add(exsisting);

        eYes = new JRadioButton("Yes");
        eYes.setBounds(300,565, 100, 30);
        eYes.setBackground(Color.WHITE);
        add(eYes);

        eNo = new JRadioButton("No");
        eNo.setBounds(450,565, 100, 30);
        eNo.setBackground(Color.WHITE);
        add(eNo);

        ButtonGroup exsistingGroup = new ButtonGroup();
        exsistingGroup.add(eNo);
        exsistingGroup.add(eYes);

        next = new JButton("Next");
        next.setBounds(600, 660, 80, 30);
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE);
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae){ 
        String sreligion = (String) religion.getSelectedItem();
        String scategory = (String) category.getSelectedItem();
        String sincome = (String) income.getSelectedItem();
        String sedu = (String) education.getSelectedItem();
        String socc = (String) occupation.getSelectedItem();
        String panNo = pan.getText();
        String aadharNo = aadhar.getText();
        String ssenior = null;
        if(sYes.isSelected()){
            ssenior = "Yes";
        }else if(sNo.isSelected()){
            ssenior = "No";
        }else{
            ssenior = "";
        }
        String sexsisting = null;
        if(eYes.isSelected()){
            sexsisting = "Yes";
        }else if(eNo.isSelected()){
            sexsisting = "No";
        }else{
            sexsisting = "";
        }

        try {
            Conn c = new Conn();
            String query = "insert into signuptwo values('"+formno+"', '"+sreligion+"', '"+scategory+"', '"+sincome+"', '"+sedu+"', '"+socc+"', '"+panNo+"', '"+aadharNo+"', '"+ssenior+"', '"+sexsisting+"')";
            c.s.executeUpdate(query);

            setVisible(false);
            new SignupThree(formno).setVisible(true);

        } catch (Exception e) {
            System.out.println(e);
        }

    }
    public static void main(String[] args) {
        new SignupTwo("");
    }
}