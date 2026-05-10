package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.border.LineBorder;

public class forgetPassword extends JFrame implements ActionListener{
    
    JLabel lblusername, lblname, Iblpassword, lblquestion, lblanswer;
    JTextField tfusername, tfname, tfpassword, tfanswer,tfquestion;
    JButton search, retrieve,back;

    
    public forgetPassword()
    {
        setBounds(350, 200, 850, 380);
        setLayout(null);
        getContentPane().setBackground( Color.WHITE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
                
        ImageIcon image1 = new ImageIcon(ClassLoader.getSystemResource("icons/forgotpassword.jpg"));
        Image image2 = image1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon image3 = new ImageIcon(image2);
        JLabel image = new JLabel(image3);
        image.setBounds(550, 40, 250, 250);
        add(image);

        JPanel panel1 =new JPanel();
        panel1.setBounds(30, 30, 500, 280);
        panel1.setLayout(null);
        add(panel1);
        
        lblusername = new JLabel("Username");
        lblusername.setFont(new Font("Tahoma", Font. BOLD, 16)); 
        lblusername.setBounds(40, 20, 100, 25);
        panel1.add(lblusername);

        tfusername= new JTextField(); 
        tfusername.setBounds (190, 20, 180, 25);
        tfusername.setBorder(BorderFactory.createEmptyBorder());
        panel1.add(tfusername);

        search = new JButton("Search");
        search.setBackground(new Color (133, 100, 233)); 
        search.setForeground(Color. WHITE); 
        search.setFont(new Font("Arial", Font. BOLD, 16)); 
        search.setBounds (380, 20, 100, 25);
        search.addActionListener(this);
        panel1.add(search);
        
        lblname = new JLabel("Name"); 
        lblname.setFont(new Font("Tahoma", Font. BOLD, 16));
        lblname.setBounds (40, 60, 100, 25);
        panel1.add(lblname);

        tfname = new JTextField();
        tfname.setBounds (190, 60, 180, 25);
        tfname.setBorder(BorderFactory.createEmptyBorder()); 
        panel1.add(tfname);

        lblquestion = new JLabel("Security Question"); 
        lblquestion.setFont(new Font("Tahoma", Font. BOLD, 16)); 
        lblquestion.setBounds(40, 100, 150, 25); 
        panel1.add(lblquestion);

        tfquestion = new JTextField(); 
        tfquestion.setBorder(BorderFactory.createEmptyBorder()); 
        tfquestion.setBounds (190, 100, 180, 25);
        panel1.add(tfquestion);

        lblanswer= new JLabel("Answer");
        lblanswer.setFont(new Font("Tahoma", Font. BOLD, 16));
        lblanswer.setBounds (40, 140, 150, 25); 
        panel1.add(lblanswer);

        tfanswer = new JTextField();
        tfanswer.setBounds(190, 140, 180, 25);
        tfanswer.setBorder(BorderFactory.createEmptyBorder()); 
        panel1.add(tfanswer); 

        retrieve = new JButton("Retrieve");
        retrieve.setBackground (new Color (133, 100, 233)); 
        retrieve.setForeground(Color. WHITE);
        retrieve.setFont(new Font("Arial", Font. BOLD, 16)); 
        retrieve.setBounds (380, 140, 100, 25);
        retrieve.addActionListener(this);
        panel1.add(retrieve);
        
        
        Iblpassword = new JLabel("Password");
        Iblpassword.setFont(new Font("Tahoma", Font. BOLD, 16)); 
        Iblpassword.setBounds(40, 180, 100, 25);
        panel1.add(Iblpassword);

        tfpassword = new JTextField(); 
        tfpassword.setBounds(190, 180, 180, 25);
        tfpassword.setBorder(BorderFactory.createEmptyBorder());
        panel1.add(tfpassword);
        
        back = new JButton("Back");
        back.setBackground(new Color(37, 100, 192));
        back.setForeground(Color.WHITE);
        back.setBorder(new LineBorder(new Color(133, 193, 233)));
        back.setFont(new Font("Tahoma", Font. BOLD, 14));
        back.setBounds (200,230, 100, 30);
        back.addActionListener(this);
        panel1.add(back);
        
        setVisible(true);
    }
    
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search)
        {
            try 
            {
                String query = "select * from account where username ='"+tfusername.getText()+"'";
                Conn c = new Conn();
                
                ResultSet rs = c.s.executeQuery(query);
                while (rs.next())
                {
                    tfname.setText(rs.getString("name"));
                    tfquestion.setText(rs.getString("security"));
                }
            }
            
            catch(SQLException e)
            { 
                e.printStackTrace();
            } 
        }
        else if(ae.getSource()  == retrieve  )
                {
                    try 
                        {
                            String query = "select * from account where answer ='"+tfanswer.getText()+"'AND username='"+tfusername.getText()+"'";
                            Conn c = new Conn();

                            ResultSet rs = c.s.executeQuery(query);
                            while (rs.next())
                            {
                                tfpassword.setText(rs.getString("passward"));
                            }
                        }

                        catch(SQLException e)
                        { 
                            e.printStackTrace();
                        } 
                }
        else if (ae.getSource() == back)
        {
            setVisible(false);
            LogIn logIn = new LogIn();
        }
    }
    
    public static void main(String[] args) {
        forgetPassword forgetPassword = new forgetPassword();
    }

    
    
}
