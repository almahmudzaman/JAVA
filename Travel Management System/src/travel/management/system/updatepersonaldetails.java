package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;
import java.sql.*;

public class updatepersonaldetails extends JFrame implements ActionListener
{
    JPanel p1;
    JLabel headline,usename,name,id,num,gender,country,address,phone,email;
    JTextField usename_text,name_text,id_text,num_text,gender_text,country_text,address_text,phone_text,email_text;
     JButton add, back,clear;
    String username;
    
    public updatepersonaldetails(String username)
    {
        this.username=username;
        setLayout(null);
        setBounds (490,230,940,500);
        getContentPane().setBackground( Color.white);
        
        
        p1=new JPanel();
        p1.setBounds(365, 5, 555, 455);
        p1.setBackground(Color.ORANGE);
        p1.setLayout(null);
        add(p1);

         headline= new JLabel("“Discover What’s Changed: Detailed Update Information”");
        headline.setFont(new Font("Bodoni MT", Font.BOLD,22));
        headline.setForeground(new Color(37, 50, 192));
        headline.setBounds(05, 05, 555, 35); 
        p1.add(headline);
        
         usename= new JLabel("Username");
        usename.setFont(new Font("Lato", Font.BOLD,17)); 
        usename.setBounds(100, 40, 125, 35); 
        p1.add(usename);

        
        usename_text = new JTextField();
        usename_text.setBounds (200, 45, 230, 27);
        usename_text.setFont(new Font("Century", Font.PLAIN,16)); 
        usename_text.setBorder(BorderFactory.createEmptyBorder());
        p1.add(usename_text);
        
         name= new JLabel("Name");
        name.setFont(new Font("Lato", Font.BOLD,17)); 
        name.setBounds(100, 75, 125, 35); 
        p1.add(name);
        
        name_text = new JTextField();
        name_text.setBounds (200, 80, 230, 27);
        name_text.setFont(new Font("Century", Font.PLAIN,16));
        name_text.setBorder(BorderFactory.createEmptyBorder());
        p1.add(name_text);
        
         id= new JLabel("ID Type");
        id.setFont(new Font("Lato", Font.BOLD,17)); 
        id.setBounds(100, 110, 125, 35); 
        p1.add(id);

        id_text = new JTextField();
        id_text.setBounds (200, 115, 230, 27);
        id_text.setFont(new Font("Century", Font.PLAIN,16));
        id_text.setBorder(BorderFactory.createEmptyBorder());
        p1.add(id_text);       
        
         num= new JLabel("Number");
        num.setFont(new Font("Lato", Font.BOLD,17)); 
        num.setBounds(100, 150, 125, 35); 
        p1.add(num);     
        
        num_text = new JTextField();
        num_text.setBounds (200, 155, 230, 27);
        num_text.setFont(new Font("Century", Font.PLAIN,16));
        num_text.setBorder(BorderFactory.createEmptyBorder());
        p1.add(num_text);        
        
        gender= new JLabel("Gender");
        gender.setFont(new Font("Lato", Font.BOLD,17)); 
        gender.setBounds(100, 190, 125, 35); 
        p1.add(gender);

        gender_text = new JTextField();
        gender_text.setBounds (200, 195, 230, 27);
        gender_text.setFont(new Font("Century", Font.PLAIN,16));
        gender_text.setBorder(BorderFactory.createEmptyBorder());
        p1.add(gender_text);        
        
                
         country= new JLabel("Country");
        country.setFont(new Font("Lato", Font.BOLD,17)); 
        country.setBounds(100, 230, 125, 35); 
        p1.add(country);

         country_text = new JTextField();
        country_text.setBounds (200, 235, 230, 27);
        country_text.setFont(new Font("Century", Font.PLAIN,16));
        country_text.setBorder(BorderFactory.createEmptyBorder());
        p1.add(country_text);        
        
         address= new JLabel("Address");
        address.setFont(new Font("Lato", Font.BOLD,17)); 
        address.setBounds(100, 270, 125, 35); 
        p1.add(address);

         address_text = new JTextField();
        address_text.setBounds (200, 275, 230, 27);
        address_text.setFont(new Font("Century", Font.PLAIN,16)); 
        address_text.setBorder(BorderFactory.createEmptyBorder());
        p1.add(address_text);        
        
         phone= new JLabel("Phone");
        phone.setFont(new Font("Lato", Font.BOLD,17)); 
        phone.setBounds(100, 310, 125, 35); 
        p1.add(phone);

         phone_text = new JTextField();
        phone_text.setBounds (200, 315, 230, 27);
        phone_text.setFont(new Font("Century", Font.PLAIN,16));
        phone_text.setBorder(BorderFactory.createEmptyBorder());
        p1.add(phone_text);        
        
         email= new JLabel("Email");
        email.setFont(new Font("Lato", Font.BOLD,17)); 
        email.setBounds(100, 350, 125, 35); 
        p1.add(email);

        email_text = new JTextField();
        email_text.setBorder(BorderFactory.createEmptyBorder());
        email_text.setBounds (200, 355, 230, 27);
        email_text.setFont(new Font("Century", Font.PLAIN,16)); 
        p1.add(email_text);           
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/updated-details.jpg"));
        JLabel image = new JLabel(i1);
        image.setBounds (-20, -10, 400, 480);
        add (image);
        
        
        add = new JButton("Update");
        add.setBackground(new Color(133, 100, 233));
        add.setForeground(Color.WHITE);
        add.setBorder(new LineBorder( Color.white));
        add.setFont(new Font("Tahoma", Font. BOLD, 16)); 
        add.setBounds (90, 400, 100, 30);
        add.addActionListener(this);
        p1.add(add);


        back = new JButton("Back");
        back.setBackground(new Color(133, 100, 233));
        back.setForeground(Color.WHITE);
        back.setBorder(new LineBorder( Color.white));
        back.setFont(new Font("Tahoma", Font. BOLD, 16));
        back.setBounds (215,400, 100, 30);
        back.addActionListener(this);
        p1.add(back);        

        clear = new JButton("Clear");
        clear.setBackground(new Color(133, 100, 233));
        clear.setForeground(Color.WHITE);
        clear.setBorder(new LineBorder( Color.white));
        clear.setFont(new Font("Tahoma", Font.BOLD, 16));
        clear.setBounds(340, 400, 100, 30);
        clear.addActionListener(this);
        p1.add(clear);
        
        try
        {
            Conn c = new Conn();
            ResultSet r=c.s.executeQuery("select * from customer where username ='"+username+"'");
            while(r.next())
            {
                usename_text.setText(r.getString("username"));
                name_text.setText(r.getString("name"));
                id_text.setText(r.getString("id"));
                num_text.setText(r.getString("num"));
                gender_text.setText(r.getString("gender"));
                country_text.setText(r.getString("country"));
                address_text.setText(r.getString("address"));
                phone_text.setText(r.getString("phone"));
                email_text.setText(r.getString("email"));
                
            }
        }
        
        catch(Exception e)
                {
                    e.printStackTrace();                    
                }
        
        setVisible(true);
    }
    
    
    /*public static void main(String[] args) {
        new updatepersonaldetails("");
    }*/

    @Override
    public void actionPerformed(ActionEvent ae) {
         if (ae.getSource() == add)
        {
            username = usename_text.getText();
            String name = name_text.getText().trim();
            String id =id_text.getText();
            String num = num_text.getText();
            String gender =gender_text.getText();
            String country = country_text.getText();
            String address = address_text.getText();
            String phone = phone_text.getText();
            String email = email_text.getText();

            if(username.isEmpty() || name.isEmpty() || id.isEmpty() ||num.isEmpty() || gender.isEmpty() || country.isEmpty() || address.isEmpty() || phone.isEmpty() || email.isEmpty()) 
            {

                JOptionPane.showMessageDialog(null, "Incomplete information");
            }
         
                else 
                    {
                        String query = "update customer SET username='"+username+"', name='"+name+"', id= '"+id+"', num= '"+num+"', gender= '"+gender+"', country= '"+country+"', address = '"+address+"', phone= '"+phone+"', email ='"+email+"' where username = '"+username+"'";
                    try
                    {  
                        Conn c =new Conn();  
                        c.s.executeUpdate(query);

                        JOptionPane.showMessageDialog(null, "Personal Details updated Successfully");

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
                
                id_text.setText("");
                num_text.setText("");
                gender_text.setText("");
                country_text.setText("");
                address_text.setText("");
                phone_text.setText("");
                email_text.setText("");
            }
    }
    
}
