package travel.management.system;
/*
import javax.swing.*;
import java.awt.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.border.LineBorder;

public class Signup extends JFrame
{
    Signup()
    {
        setBounds(350,200,900,450);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JPanel panel1 = new JPanel();
        panel1.setBackground(new Color(133, 193, 233));
        panel1.setBounds(0, 0, 500, 400);
        panel1.setLayout(null);
        add(panel1);

        
        
        JTextArea headline;
        headline = new JTextArea(
                """
                            Empower Your Journey: Begin Your 
                                    Adventure with Us Today!""");
        headline.setEditable(false);
        headline.setOpaque(false);
        headline.setFont(new Font("Arial Rounded MT Bold", Font.BOLD,19));
        headline.setForeground(Color.darkGray);
        headline.setBounds (50, 20, 400, 50);
        panel1.add(headline);
        
        JLabel user = new JLabel("Username");
        user.setFont(new Font("Lato", Font.BOLD,17)); 
        user.setBounds (50, 80, 125, 35);
        panel1.add(user);
        
        JTextField user_text = new JTextField();
        user_text.setBounds (200, 85, 230, 25);
        user_text.setFont(new Font("Arial", Font.PLAIN,17)); 
        user_text.setBorder(BorderFactory.createEmptyBorder());
        panel1.add(user_text);

        
        JLabel name= new JLabel("Name");
        name.setFont(new Font("Lato", Font.BOLD,17)); 
        name.setBounds(50, 125, 125, 35); 
        panel1.add(name);
        
        JTextField name_text = new JTextField();
        name_text.setBounds (200, 130, 230, 25);
        name_text.setFont(new Font("Arial", Font.PLAIN,17)); 
        name_text.setBorder(BorderFactory.createEmptyBorder());
        panel1.add(name_text);
        
        JLabel password= new JLabel("Password");
        password.setFont(new Font("Lato", Font. BOLD,17)); 
        password.setBounds (50, 170, 125, 35);
        panel1.add(password);
        
        JPasswordField pass_text = new JPasswordField(); 
        pass_text.setBounds (200, 175, 230, 25);
        pass_text.setBorder(BorderFactory.createEmptyBorder());
        panel1.add(pass_text);
        
        JLabel confirmPassword = new JLabel("Confirm Password");
        confirmPassword.setFont(new Font("Lato", Font.BOLD, 16));
        confirmPassword.setBounds(50, 210, 150, 35); 
        panel1.add(confirmPassword);

        JPasswordField confirmPassText = new JPasswordField();
        confirmPassText.setBounds(200, 215, 230, 25); 
        confirmPassText.setBorder(BorderFactory.createEmptyBorder());
        panel1.add(confirmPassText);

        JLabel security = new JLabel("Security Question"); 
        security.setFont(new Font("Lato", Font. BOLD,16)); 
        security.setBounds (50, 260, 140, 35);
        panel1.add(security);

        Choice secure = new Choice();
        secure.add("Fav Character from The Boys"); 
        secure.add("Fav Marvel superhero"); 
        secure.add("Your chi1dhood superhero"); 
        secure.setFont(new Font("Lato", Font. PLAIN,14));
        secure.setBounds (200, 265, 230, 35); 
        panel1.add(secure);
        
        JLabel answer = new JLabel("Answer"); 
        answer.setFont(new Font("Lato", Font. BOLD,17));
        answer.setBounds(50, 310, 125, 35); 
        panel1.add(answer);
        
        JTextField ans_text= new JTextField(); 
        ans_text.setBounds (200, 315, 230, 25);
        ans_text.setFont(new Font("Arial", Font.PLAIN,17)); 
        ans_text.setBorder(BorderFactory.createEmptyBorder()); 
        panel1.add(ans_text);

        
        JButton create = new JButton("Create");
        create.setBounds (100, 360, 100, 30);
        create.setFont(new Font("Lato", Font.BOLD, 20));
        create.setBackground(new Color(37, 100, 192));
        create.setForeground(Color.WHITE);
        create.setBorder(new LineBorder(new Color(133, 193, 233))); 
        panel1.add(create);
        
        JButton back = new JButton("Back"); 
        back.setBounds (280, 360, 100, 30);
        back.setFont(new Font("Lato", Font.BOLD, 20));
        back.setBackground(new Color(37, 100, 192));
        back.setForeground(Color.WHITE);
        back.setBorder(new LineBorder(new Color(133, 193, 233))); 
        panel1.add(back);
        
        
        ImageIcon image1 = new ImageIcon(ClassLoader.getSystemResource("icons/signup.png"));
        Image image2 = image1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon image3 = new ImageIcon(image2);
        JLabel image = new JLabel(image3);
        image.setBounds(480, 20, 380, 380);
        add(image);

        setVisible(true);
    }
    
    
    
    public static void main(String[] args) {
        Signup signup = new Signup();
    }
    
}
*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.LineBorder;

public class Signup extends JFrame implements ActionListener {
    
    JButton create, back,clear;
    JLabel lblusername, lblname, Iblpassword, lblsecurity, lblanswer;
    JTextField tfusername, tfname, tfpassword, tfanswer;
    Choice security;

    Signup () {
        setBounds (350, 200, 900, 360);
        getContentPane().setBackground(Color. WHITE); 
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel p1 = new JPanel(); 
        p1.setBackground(new Color (133, 193, 233)); 
        p1.setBounds(0, 0, 500, 400);
        p1.setLayout(null);
        add (p1);

        lblusername = new JLabel("Username");
        lblusername.setFont(new Font("Tahoma", Font. BOLD, 14)); 
        lblusername.setBounds(50, 20, 125, 25);
        p1.add(lblusername);

        tfusername= new JTextField(); 
        tfusername.setBounds (190, 20, 180, 25);
        tfusername.setFont(new Font("Lato", Font.PLAIN, 14));
        tfusername.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfusername);

        lblname = new JLabel("Name"); 
        lblname.setFont(new Font("Tahoma", Font. BOLD, 14));
        lblname.setBounds (50, 60, 125, 25);
        p1.add(lblname);

        tfname = new JTextField();
        tfname.setBounds (190, 60, 180, 25);
        tfname.setFont(new Font("Lato", Font.PLAIN, 14));
        tfname.setBorder(BorderFactory.createEmptyBorder()); 
        p1.add(tfname);

        Iblpassword = new JLabel("Password");
        Iblpassword.setFont(new Font("Tahoma", Font. BOLD, 14)); 
        Iblpassword.setBounds(50, 100, 125, 25);
        p1.add(Iblpassword);

        tfpassword = new JTextField(); 
        tfpassword.setBounds(190, 100, 180, 25);
        tfpassword.setFont(new Font("Lato", Font.PLAIN, 14));
        tfpassword.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfpassword);

        lblsecurity = new JLabel("Security Question"); 
        lblsecurity.setFont(new Font("Tahoma", Font. BOLD, 14)); 
        lblsecurity.setBounds(50, 140, 125, 25); 
        p1.add(lblsecurity);

        security = new Choice(); 
        security.setFont(new Font("Lato", Font.PLAIN, 14));
        security.add("Your Lucky number"); 
        security.add("Fav Character from The Boys"); 
        security.add("Fav Marvel superhero");
        security.add("Your chisdhood superhero");
        security.setBounds (190, 140, 180, 25);
        p1.add(security);

        lblanswer= new JLabel("Answer");
        lblanswer.setFont(new Font("Tahoma", Font. BOLD, 14));
        lblanswer.setBounds (50, 180, 125, 25); 
        p1.add(lblanswer);

        tfanswer = new JTextField();
        tfanswer.setBounds(190, 180, 180, 25);
        tfanswer.setFont(new Font("Lato", Font.PLAIN, 14));
        tfanswer.setBorder(BorderFactory.createEmptyBorder()); 
        p1.add(tfanswer); 

        create = new JButton("Create");
        create.setBackground(new Color(37, 100, 192));
        create.setForeground(Color.WHITE);
        create.setBorder(new LineBorder(new Color(133, 193, 233)));
        create.setFont(new Font("Tahoma", Font. BOLD, 14)); 
        create.setBounds (80, 250, 100, 30);
        create.addActionListener(this);
        p1.add(create);

        back = new JButton("Back");
        back.setBackground(new Color(37, 100, 192));
        back.setForeground(Color.WHITE);
        back.setBorder(new LineBorder(new Color(133, 193, 233)));
        back.setFont(new Font("Tahoma", Font. BOLD, 14));
        back.setBounds (200,250, 100, 30);
        back.addActionListener(this);
        p1.add(back);

        clear = new JButton("Clear");
        clear.setBackground(new Color(37, 100, 192));
        clear.setForeground(Color.WHITE);
        clear.setBorder(new LineBorder(new Color(133, 193, 233)));
        clear.setFont(new Font("Tahoma", Font.BOLD, 14));
        clear.setBounds(320, 250, 100, 30);
        clear.addActionListener(this);
        p1.add(clear);
        
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/signup.png"));
        Image i2 = i1.getImage().getScaledInstance (250, 250, Image. SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2); 
        JLabel image = new JLabel(i3);
        image.setBounds (580, 50, 250, 250);
        add (image);

        setVisible(true);
    }

    
    @Override
    public void actionPerformed(ActionEvent ae)
    {
        if (ae.getSource() == create)
        {
            String username = tfusername.getText();
            String name = tfname.getText();
            String password = tfpassword.getText();
            String question = security.getSelectedItem();
            String answer = tfanswer.getText();

            if(username.isEmpty() || name.isEmpty() || password.isEmpty() || answer.isEmpty()) 
            {
                if(username.isEmpty() && name.isEmpty() && password.isEmpty() && answer.isEmpty()) 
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
                String query = "Insert into account values('"+username+"','"+name+"','"+password+"','"+question+"','"+answer+"')";
                try
                {  
                    Conn c =new Conn();  
                    c.s.executeUpdate(query);

                    JOptionPane.showMessageDialog(null, "Account Created Successfully");
                    dispose();
                    LogIn logIn = new LogIn();
                }
                catch(Exception e)
                { 
                    e.printStackTrace();
                } 
            }
        } 
        else if (ae.getSource() == back) 
        {
            setVisible(false);
            LogIn logIn = new LogIn();
        } 
        else if (ae.getSource() == clear) 
        {
            tfusername.setText("");
            tfname.setText("");
            tfpassword.setText("");
            tfanswer.setText("");
            security.select(0);
        }
}


    public static void main(String[] args) {
        Signup signup = new Signup();
    }
}

