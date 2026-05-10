package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;
import java.sql.*;

public class viewdetails  extends JFrame implements ActionListener
{
JButton back;
String username;
  //  JPanel p1;
    JLabel headline,usename,name,id,num,gender,country,address,phone,email;
    JLabel usename_text,name_text,id_text,num_text,gender_text,country_text,address_text,phone_text,email_text;
    
    public viewdetails(String username)
    {
        this.username=username;

        setBounds(300, 0, 920, 820);
        setLayout(null);
        getContentPane().setBackground( Color.WHITE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/view-frame.png"));
        Image i2 = i1.getImage().getScaledInstance (900, 800, Image. SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2); 
        JLabel image = new JLabel(i3);
        image.setBounds (0, 0, 900, 800);
        add (image);
        
        
//        “View Extensive Details Below Here”
         headline= new JLabel("“View Extensive Details Below Here”");
        headline.setFont(new Font("Bodoni MT", Font.BOLD,24));
        headline.setForeground( Color.RED);
        headline.setBounds(270, 225, 450, 35); 
        image.add(headline);

        
         usename= new JLabel("Username : ");
        usename.setFont(new Font("Lato", Font.BOLD,22)); 
        usename.setBounds(330, 260, 145, 35); 
        image.add(usename);

        
        usename_text = new JLabel(/*"sourav"*/);
        usename_text.setBounds (465, 264, 130, 27);
        usename_text.setFont(new Font("Agency FB", Font.PLAIN,28)); 
        usename_text.setBorder(BorderFactory.createEmptyBorder());
        image.add(usename_text);
        
        name= new JLabel("Name : ");
        name.setFont(new Font("Lato", Font.BOLD,18)); 
        name.setBounds(250, 300, 125, 35); 
        image.add(name);
        
        name_text = new JLabel(/*"sourav zaman"*/);
        name_text.setBounds (315, 303, 230, 27);
        name_text.setFont(new Font("Agency FB", Font.PLAIN,22));
        name_text.setBorder(BorderFactory.createEmptyBorder());
        image.add(name_text);
        
        id= new JLabel("ID : ");
        id.setFont(new Font("Lato", Font.BOLD,19)); 
        id.setBounds(250, 350, 125, 35); 
        image.add(id);

        id_text = new JLabel(/*"PASSPORT"*/);
        id_text.setBounds (290, 355, 230, 27);
        id_text.setFont(new Font("Agency FB", Font.PLAIN,20));
        id_text.setBorder(BorderFactory.createEmptyBorder());
        image.add(id_text);       
        
        num= new JLabel("Number :");
        num.setFont(new Font("Lato", Font.BOLD,17)); 
        num.setBounds(250, 400, 125, 35); 
        image.add(num);     
        
        num_text = new JLabel(/*"541548545646"*/);
        num_text.setBounds (330, 406, 230, 27);
        num_text.setFont(new Font("Agency FB", Font.PLAIN,18));
        num_text.setBorder(BorderFactory.createEmptyBorder());
        image.add(num_text);        
        
        gender= new JLabel("Gender : ");
        gender.setFont(new Font("Lato", Font.BOLD,18)); 
        gender.setBounds(250, 450, 125, 35); 
        image.add(gender);

        gender_text = new JLabel(/*"Female"*/);
        gender_text.setBounds (330, 454, 130, 27);
        gender_text.setFont(new Font("Agency FB", Font.PLAIN,21));
        gender_text.setBorder(BorderFactory.createEmptyBorder());
        image.add(gender_text);        
        
                
         country= new JLabel("Country :");
        country.setFont(new Font("Lato", Font.BOLD,17)); 
        country.setBounds(435, 300, 125, 35); 
        image.add(country);

         country_text = new JLabel(/*"Bangladesh"*/);
        country_text.setBounds (520, 305, 230, 27);
        country_text.setFont(new Font("Agency FB", Font.PLAIN,21));
        country_text.setBorder(BorderFactory.createEmptyBorder());
        image.add(country_text);        
        
         address= new JLabel("Address :");
        address.setFont(new Font("Lato", Font.BOLD,17)); 
        address.setBounds(425, 350, 125, 35); 
        image.add(address);

         address_text = new JLabel(/*"Vatara,Dhaka"*/);
        address_text.setBounds (515, 355, 230, 27);
        address_text.setFont(new Font("Agency FB", Font.PLAIN,20)); 
        address_text.setBorder(BorderFactory.createEmptyBorder());
        image.add(address_text);        
        
         phone= new JLabel("Phone :");
        phone.setFont(new Font("Lato", Font.BOLD,18)); 
        phone.setBounds(435, 400, 125, 35); 
        image.add(phone);

         phone_text = new JLabel(/*"01065247132"*/);
        phone_text.setBounds (510, 405, 230, 27);
        phone_text.setFont(new Font("Agency FB", Font.PLAIN,20));
        phone_text.setBorder(BorderFactory.createEmptyBorder());
        image.add(phone_text);        
        
         email= new JLabel("Email :");
        email.setFont(new Font("Lato", Font.BOLD,18)); 
        email.setBounds(425, 453, 125, 35); 
        image.add(email);

        email_text = new JLabel(/*"sourav_zaman@gamil.com"*/);
        email_text.setBorder(BorderFactory.createEmptyBorder());
        email_text.setBounds (488, 456, 230, 27);
        email_text.setFont(new Font("Agency FB", Font.PLAIN,20)); 
        image.add(email_text);         
         
        back = new JButton("Back");
        back.setBackground(new Color(133, 100, 233));
        back.setForeground(Color.WHITE);
        back.setBorder(new LineBorder( Color.white));
        back.setFont(new Font("Tahoma", Font. BOLD, 17));
        back.setBounds (400,510, 100, 30);
        back.addActionListener(this);
        image.add(back);
        
        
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

    @Override
    public void actionPerformed(ActionEvent e)
    {
     if (e.getSource() == back) 
            {
                setVisible(false);
                    dashBoard d = new dashBoard(username);
            } 
    }
    
    public static void main(String[] args) {
        new viewdetails ("");
    }
}
