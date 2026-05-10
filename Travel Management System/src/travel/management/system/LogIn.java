package travel.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import javax.swing.*;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.border.LineBorder;
import java.awt.event.*;
import java.sql.*;

public class LogIn extends JFrame implements ActionListener
{
    JButton login,signup,password;
    JTextField text_user;
    JPasswordField text_pass;
    
    LogIn ()
    {
        setSize (900,400);
        setLocation(350,200);
        setLayout(null);
        getContentPane().setBackground(new Color(37, 150, 192));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel1 =new JPanel();
        panel1.setBackground(Color.WHITE);
        panel1.setBounds(0, 0, 400, 400);
        panel1.setLayout(null);
        add(panel1);
        
        ImageIcon image1 = new ImageIcon(ClassLoader.getSystemResource("icons/login.gif"));
        Image image2 = image1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon image3 = new ImageIcon(image2);
        JLabel image = new JLabel(image3);
        image.setBounds(0, 0, 380, 380);
        panel1.add(image);
        
        JPanel panel2= new JPanel();
        panel2.setLayout(null);
        panel2.setBounds(420, 20, 450, 320);
        add(panel2);
        
        JLabel user =new JLabel("Username:");
        user.setBounds(60, 30, 150, 25);
        user.setFont(new Font("Lato", Font.BOLD, 20));
        panel2.add(user);
        
        text_user = new JTextField();
        text_user.setBounds(60, 60, 340, 30);
        text_user.setFont(new Font("Lato", Font.PLAIN, 18));
        panel2.add(text_user);
        
        JLabel pass =new JLabel("Password:");
        pass.setBounds(60, 100, 150, 25);
        pass.setFont(new Font("Lato", Font.BOLD, 20));
        panel2.add(pass);
        
        text_pass = new JPasswordField();
        text_pass.setBounds(60, 130, 340, 30);
        text_pass.setFont(new Font("Lato", Font.PLAIN, 18));
        panel2.add(text_pass);
        
         login = new JButton("Login");
        login.setBounds (80, 180, 130, 30);
        login.setFont(new Font("Lato", Font.BOLD, 20));
        login.setBackground(new Color(37, 100, 192));
        login.setForeground(Color.WHITE);
        login.setBorder(new LineBorder(new Color(133, 193, 233))); 
        login.addActionListener(this);
        panel2.add(login);

         signup = new JButton("Signup");
        signup.setBounds(250, 180, 130, 30);
        signup.setFont(new Font("Lato", Font.BOLD, 20));
        signup.setBackground(new Color (37, 100, 192));
        signup.setForeground(Color.WHITE);
        signup.setBorder(new LineBorder (new Color (133, 193, 233))); 
        signup.addActionListener(this);
        panel2.add(signup);       
        
         password = new JButton("Forget Password"); 
        password.setBounds (140, 230, 170, 30);
        password.setFont(new Font("Lato", Font.BOLD, 18));
        password.setBackground(new Color (37, 100, 192)); 
        password.setForeground(Color.WHITE);
        password.setBorder(new LineBorder(new Color (133, 193, 233)));
        password.addActionListener(this);
        panel2.add(password);

        JLabel text = new JLabel("Trouble in login..."); 
        text.setBounds (20, 225, 150, 20);
        text.setForeground(Color.RED);
        panel2.add(text);        
        setVisible(true);
    }
  
    @Override
    public void actionPerformed(ActionEvent ae) 
    {
        if (ae.getSource() == login)
                {
                    try
                    {
                        String username = text_user.getText();
                        String passward = new String(text_pass.getPassword());
                        
                        String query = "select * from account where username = '"+username+"'AND passward ='"+passward+"'";
                        Conn c =new Conn();
                         ResultSet rs=c.s.executeQuery(query);
                         if(rs.next())
                         {
                             setVisible(false);
                             new loading(username);
                         }
                         else
                         {
                                                 JOptionPane.showMessageDialog(null, "Incorrect username or password");
                         }
                    }
                    catch(Exception e)
                     { 
                         e.printStackTrace();
                     } 
                   
                }
                else if(ae.getSource()  == signup  )
                        {
                             setVisible(false);
                             Signup signup = new Signup();
                        }
                else if (ae.getSource() == password)
                {
                    setVisible(false);
                   forgetPassword forgetPassword = new forgetPassword();
                }
    }
    
    public static void main(String[] args)
    {
        new LogIn();
    }


}
