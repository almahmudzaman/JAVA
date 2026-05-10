package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;
import java.sql.*;

public class addPersonalDetails extends JFrame implements ActionListener
{
    JPanel p1;
    JLabel headline,usename,name,id,num,gender,country,address,phone,email;
    JTextField usename_text,name_text,num_text,country_text,address_text,phone_text,email_text;
    JComboBox<String> idComboBox;
    JRadioButton male, female;
     JButton add, back,clear;
     ButtonGroup gender_button;
    String username;
    
    public addPersonalDetails(String username)
    {
        this.username=username;
        setLayout(null);
        setBounds (490,230,900,500);
        getContentPane().setBackground(new Color(37, 150, 192));
        
        
        p1=new JPanel();
        p1.setBounds(10, 10, 490, 445);
        p1.setBackground(Color.WHITE);
        p1.setLayout(null);
        add(p1);

         headline= new JLabel("“Let’s Get Personal: Share Your Details!”");
        headline.setFont(new Font("Bodoni MT", Font.BOLD,25));
        headline.setForeground(new Color(37, 50, 192));
        headline.setBounds(40, 05, 525, 35); 
        p1.add(headline);
        
         usename= new JLabel("Username");
        usename.setFont(new Font("Lato", Font.BOLD,17)); 
        usename.setBounds(70, 40, 125, 35); 
        p1.add(usename);

        
        usename_text = new JTextField();
        usename_text.setBounds (170, 45, 230, 27);
        usename_text.setFont(new Font("Arial", Font.PLAIN,14)); 
        p1.add(usename_text);
        
         name= new JLabel("Name");
        name.setFont(new Font("Lato", Font.BOLD,17)); 
        name.setBounds(70, 75, 125, 35); 
        p1.add(name);
        
         name_text = new JTextField();
        name_text.setBounds (170, 80, 230, 27);
        name_text.setFont(new Font("Arial", Font.PLAIN,14)); 
        p1.add(name_text);
        
         id= new JLabel("ID Type");
        id.setFont(new Font("Lato", Font.BOLD,17)); 
        id.setBounds(70, 110, 125, 35); 
        p1.add(id);

        String[] IDOptions = {"PASSPORT", "National ID", "Votarcard"};
        idComboBox = new JComboBox<>(IDOptions);
        idComboBox.setName("Identity");
        idComboBox.setBounds(170, 115, 230, 27);
        idComboBox.setBackground(Color.WHITE);
        idComboBox.setFont(new Font("Lato", Font.PLAIN, 14));
        p1.add(idComboBox);        
        
         num= new JLabel("Number");
        num.setFont(new Font("Lato", Font.BOLD,17)); 
        num.setBounds(70, 150, 125, 35); 
        p1.add(num);     
        
         num_text = new JTextField();
        num_text.setBounds (170, 155, 230, 27);
        num_text.setFont(new Font("Arial", Font.PLAIN,14)); 
        p1.add(num_text);        
        
         gender= new JLabel("Gender");
        gender.setFont(new Font("Lato", Font.BOLD,17)); 
        gender.setBounds(70, 190, 125, 35); 
        p1.add(gender);

        male = new JRadioButton("Male"); 
        male.setBounds (185, 195, 80, 25);
        male.setBackground( Color.white);
        male.setFont(new Font("Lato", Font.PLAIN,16)); 
        male.setBorder(BorderFactory.createEmptyBorder()); 
        p1.add(male);        
         
        female = new JRadioButton("Female"); 
        female.setBounds (300, 195, 80, 25);
        female.setBackground( Color.white);
        female.setFont(new Font("Lato", Font.PLAIN,16)); 
        female.setBorder(BorderFactory.createEmptyBorder()); 
        p1.add(female);    
            
        gender_button= new ButtonGroup();
        gender_button.add(male);
        gender_button.add(female);
                
         country= new JLabel("Country");
        country.setFont(new Font("Lato", Font.BOLD,17)); 
        country.setBounds(70, 230, 125, 35); 
        p1.add(country);

         country_text = new JTextField();
        country_text.setBounds (170, 235, 230, 27);
        country_text.setFont(new Font("Arial", Font.PLAIN,14)); 
        p1.add(country_text);        
        
         address= new JLabel("Address");
        address.setFont(new Font("Lato", Font.BOLD,17)); 
        address.setBounds(70, 270, 125, 35); 
        p1.add(address);

         address_text = new JTextField();
        address_text.setBounds (170, 275, 230, 27);
        address_text.setFont(new Font("Arial", Font.PLAIN,14)); 
        p1.add(address_text);        
        
         phone= new JLabel("Phone");
        phone.setFont(new Font("Lato", Font.BOLD,17)); 
        phone.setBounds(70, 310, 125, 35); 
        p1.add(phone);

         phone_text = new JTextField();
        phone_text.setBounds (170, 315, 230, 27);
        phone_text.setFont(new Font("Arial", Font.PLAIN,14)); 
        p1.add(phone_text);        
        
         email= new JLabel("Email");
        email.setFont(new Font("Lato", Font.BOLD,17)); 
        email.setBounds(70, 350, 125, 35); 
        p1.add(email);

         email_text = new JTextField();
        email_text.setBounds (170, 355, 230, 27);
        email_text.setFont(new Font("Arial", Font.PLAIN,14)); 
        p1.add(email_text);           
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/personal-information.png"));
        Image i2 = i1.getImage().getScaledInstance (300, 300, Image. SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2); 
        JLabel image = new JLabel(i3);
        image.setBounds (560, 90, 300, 300);
        add (image);
        
        
        add = new JButton("Create");
        add.setBackground(new Color(133, 100, 233));
        add.setForeground(Color.WHITE);
        add.setBorder(new LineBorder(new Color(133, 193, 233)));
        add.setFont(new Font("Tahoma", Font. BOLD, 16)); 
        add.setBounds (80, 400, 100, 30);
        add.addActionListener(this);
        p1.add(add);

        back = new JButton("Back");
        back.setBackground(new Color(133, 100, 233));
        back.setForeground(Color.WHITE);
        back.setBorder(new LineBorder(new Color(133, 193, 233)));
        back.setFont(new Font("Tahoma", Font. BOLD, 16));
        back.setBounds (200,400, 100, 30);
        back.addActionListener(this);
        p1.add(back);

        clear = new JButton("Clear");
        clear.setBackground(new Color(133, 100, 233));
        clear.setForeground(Color.WHITE);
        clear.setBorder(new LineBorder(new Color(133, 193, 233)));
        clear.setFont(new Font("Tahoma", Font.BOLD, 16));
        clear.setBounds(320, 400, 100, 30);
        clear.addActionListener(this);
        p1.add(clear);
        
        try
        {
            Conn c = new Conn();
            ResultSet r=c.s.executeQuery("select * from account where username ='"+username+"'");
            while(r.next())
            {
                usename_text.setText(r.getString("username"));
                name_text.setText(r.getString("name"));
            }
        }
        
        catch(Exception e)
                {
                    e.printStackTrace();                    
                }
        
        setVisible(true);
    }
    
    
    public static void main(String[] args) {
        new addPersonalDetails("");
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
         if (ae.getSource() == add)
        {
             username = usename_text.getText();
            String name = name_text.getText().trim();
            String id =(String) idComboBox.getSelectedItem();
            String num = num_text.getText();
            String gender = null;
                if(male.isSelected())
                    {  gender ="Male"; }
                else
                    {  gender ="Female"; }
            String country = country_text.getText();
            String address = address_text.getText();
            String phone = phone_text.getText();
            String email = email_text.getText();

            if(num.isEmpty() || country.isEmpty() || address.isEmpty() || phone.isEmpty() || email.isEmpty()) 
            {
                if(phone.isEmpty() && email.isEmpty() && num.isEmpty() && country.isEmpty() && address.isEmpty()) 
                    {
                        JOptionPane.showMessageDialog(null, "No information provided");
                    } 
                    else 
                    {
                        JOptionPane.showMessageDialog(null, "Incomplete information");
                    }
                } 
                else 
                    {
                        String query = "Insert into customer values('"+username+"','"+name+"','"+id+"','"+num+"','"+gender+"','"+country+"','"+address+"','"+phone+"','"+email+"')";
                    try
                    {  
                        Conn c =new Conn();  
                        c.s.executeUpdate(query);

                        JOptionPane.showMessageDialog(null, "Personal Details added Successfully");

                    }
                    catch(Exception ee)
                    { 
                        ee.printStackTrace();
                    } 
                }
            } 
            else if (ae.getSource() == back) 
            {
                setVisible(false);
            } 
            else if (ae.getSource() == clear) 
            {
                /*usename_text.setText("");
                name_text.setText("");*/
                idComboBox.setSelectedItem(0);
                num_text.setText("");
                gender_button.clearSelection();
                country_text.setText("");
                address_text.setText("");
                phone_text.setText("");
                email_text.setText("");
            }
    }
    
}
