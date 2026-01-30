package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
public class SignupTwo extends JFrame implements ActionListener{
    
    JTextField pan, other; 
    JButton next;
    JRadioButton syes, sno, eyes, eno;
    JComboBox Category, Income, Occupation, Educational; 
    String formno;
    SignupTwo(String formno){
        this.formno = formno;
        setLayout(null);
        
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
       
        JLabel additionnalDetails = new JLabel("Page 2: Additionnal Details");
        additionnalDetails.setFont(new Font("Raleway", Font.BOLD, 38));
        additionnalDetails.setBounds(140, 20, 600, 40);
        add(additionnalDetails);
        
        
        JLabel category = new JLabel("Category:");
        category.setFont(new Font("Raleway", Font.BOLD, 20));
        category.setBounds(100, 190, 200, 30);
        add(category);
        
        
        
        String valcategory[] = {"General", "OBC", "SC", "ST", "Other"};
        Category = new JComboBox(valcategory);
        Category.setBounds(300, 190, 400, 30);
        Category.setBackground(Color.WHITE);
        add(Category);
        
        
        
        JLabel income = new JLabel("Income:");
        income.setFont(new Font("Raleway", Font.BOLD, 20));
        income.setBounds(100, 240, 200, 30);
        add(income);
        
        String incomecategory[] = {"Null", "<1000,000", "<2000,000", "<5000,0000", "Upto 5000,000"};
        Income = new JComboBox(incomecategory);
        Income.setBounds(300, 240, 400, 30);
        Income.setBackground(Color.WHITE);
        add(Income);
        
       
        
           
        JLabel educational = new JLabel("Educational");
        educational.setFont(new Font("Raleway", Font.BOLD, 20));
        educational.setBounds(100, 290, 200, 30);
        add(educational);
        
       
        JLabel qualification = new JLabel("Qualification:");
        qualification.setFont(new Font("Raleway", Font.BOLD, 20));
        qualification.setBounds(100, 315, 200, 30);
        add(qualification);
        
        String educationValues[] = {"Non Graduation", "Graduate", "Post-Graduation", "Doctorate", "Others"};
        Educational = new JComboBox(educationValues);
        Educational.setBounds(300, 315, 400, 30);
        Educational.setBackground(Color.WHITE);
        add(Educational);
        
        
        JLabel occupation = new JLabel("Occupation:");
        occupation.setFont(new Font("Raleway", Font.BOLD, 20));
        occupation.setBounds(100, 390, 200, 30);
        add(occupation);
        
         String occupationValues[] = {"Salaried", "Self-Employed", "Bussiness", "Student", "Retired", "Other"};
        Occupation = new JComboBox(occupationValues);
        Occupation.setBounds(300, 390, 400, 30);
        Occupation.setBackground(Color.WHITE);
        add(Occupation);
        
        
        
        JLabel pan_number = new JLabel("Pan Number:");
        pan_number.setFont(new Font("Raleway", Font.BOLD, 20));
        pan_number.setBounds(100, 440, 200, 30);
        add(pan_number);
       
        pan = new JTextField();
        pan.setFont(new Font("Raleway", Font.BOLD, 14));
        pan.setBounds(300, 440, 400, 30);
        add(pan);
        
        
        JLabel other_number = new JLabel("other Number:");
        other_number.setFont(new Font("Raleway", Font.BOLD, 20));
        other_number.setBounds(100, 490, 200, 30);
        add(other_number);
        
        other = new JTextField();
        other.setFont(new Font("Raleway", Font.BOLD, 14));
        other.setBounds(300, 490, 400, 30);
        add(other);
        
        
        JLabel senior_citizen = new JLabel("Senior Citizen:");
        senior_citizen.setFont(new Font("Raleway", Font.BOLD, 20));
        senior_citizen.setBounds(100, 540, 200, 30);
        add(senior_citizen);
        
        syes = new JRadioButton("Yes");
        syes.setBounds(300, 540, 100, 30);
        syes.setBackground(Color.WHITE);
        add(syes);
        
        
        sno = new JRadioButton("No");
        sno.setBounds(450, 540, 100, 30);
        sno.setBackground(Color.WHITE);
        add(sno);
        
        
        ButtonGroup maritalGroup = new ButtonGroup();
        maritalGroup.add(syes);
        maritalGroup.add(sno);
        
        
        
        JLabel existing_account = new JLabel("Existing Account:");
        existing_account.setFont(new Font("Raleway", Font.BOLD, 20));
        existing_account.setBounds(100, 590, 200, 30);
        add(existing_account);
        
       eyes = new JRadioButton("Yes");
        eyes.setBounds(300, 590, 100, 30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
        
        
        eno = new JRadioButton("NO");
        eno.setBounds(450, 590, 100, 30);
        eno.setBackground(Color.WHITE);
        add(eno);
        
        
        ButtonGroup emaritalgroup = new ButtonGroup();
        emaritalgroup.add(eyes);
        emaritalgroup.add(eno);
        
        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(850, 800);
        setLocation(350, 10);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae) {
        String formno =" ";
        String scategory = (String) Category.getSelectedItem();
        String sincome = (String) Income.getSelectedItem();
        String seducation = (String) Educational.getSelectedItem();
        String soccupation = (String) Occupation.getSelectedItem();        
        String seniorcitizen = null;
        if (syes.isSelected()) {
            seniorcitizen = "Yes";
        }else if (sno.isSelected()) {
            seniorcitizen = "No";
        }
        
       
        String existingaccount = null;
        if (eyes.isSelected() ) {
           existingaccount = "Yes";
        }else if (eno.isSelected() ) {
            existingaccount = "No";
        }
        String span = pan.getText();
        String sother = other.getText();
        
        
        try {
            
                Conn c = new Conn();
                String query = "insert into signuptwo values('"+formno+"', '"+scategory+"', '"+sincome+"', '"+seducation+"', '"+soccupation+"', '"+span+"', '"+sother+"', '"+seniorcitizen+"', '"+existingaccount+"')";
                c.s.executeUpdate(query);
                setVisible(false);
                new SignupThree(formno).setVisible(true);
        }catch (Exception e){
            System.out.println(e);
        }

    }
       
    public static void main(String args[]){
        new SignupTwo("");
    }

    
    
}
