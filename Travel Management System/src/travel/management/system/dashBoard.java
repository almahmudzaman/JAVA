package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;  

public class dashBoard extends JFrame implements ActionListener
{
    JPanel p1, p2;
    ImageIcon i1,i2,i3,i4;
    Image I1,I2;
    JLabel img1,img2, head,text;
    JButton ad,ud,vd,dpd,cp,bp,vp,vh,bh,vbh,de,pay,cal,note,about;
    String username;
    public dashBoard(String username)
    {
       this.username=username;        
               setBounds(0,10,1540,800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        p1= new JPanel();
        p1.setBounds(0,0,1540,70);
        p1.setBackground(new Color(37, 80, 192));
        p1.setLayout(null);
        add(p1);
        
        i1 = new ImageIcon(ClassLoader.getSystemResource("icons/dashboard.png"));
        I1 = i1.getImage().getScaledInstance(80, 80,  Image.SCALE_DEFAULT);
        i2 = new ImageIcon(I1);
        img1 = new JLabel(i2);
        img1.setBounds(10,10,70,70);
        p1.add(img1);
        
        head = new JLabel("DASHBOARD");
        head.setBounds(80,10,300,60);
        head.setForeground(Color.white);
        head.setFont(new Font ("Aptos Black",Font.BOLD,35));
        p1.add(head);
        
        p2=new JPanel();
        p2.setBounds(05,75,310,680);
        p2.setBackground(new Color(37, 80, 192));
        p2.setLayout(null);
        add(p2);
        
        ad = new JButton("Add Personal Details" );
        ad.setBounds(05,01,300,44);
        ad.setBackground(new Color(37, 80, 192));
        ad.setForeground(Color.white);
        ad.setFont(new Font("Calibri (Body)",Font.BOLD,22));
        ad.setBorder(BorderFactory.createLineBorder(Color.black, 2));
        ad.addActionListener(this);
        p2.add(ad);
        
        ud = new JButton("Update Personal Details" );
        ud.setBounds(05,45,300,45);
        ud.setBackground(new Color(37, 80, 192));
        ud.setForeground(Color.white);
        ud.setFont(new Font("Calibri (Body)",Font.BOLD,22));
        ud.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        ud.addActionListener(this);
        p2.add(ud);
        
        vd = new JButton("View Details" );
        vd.setBounds(05,90,300,45);
        vd.setBackground(new Color(37, 80, 192));
        vd.setForeground(Color.white);
        vd.setFont(new Font("Calibri (Body)",Font.BOLD,22));
        vd.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        vd.addActionListener(this);
        p2.add(vd);
        
        dpd = new JButton("Delete Personal Details" );
        dpd.setBounds(05,135,300,45);
        dpd.setBackground(new Color(37, 80, 192));
        dpd.setForeground(Color.white);
        dpd.setFont(new Font("Calibri (Body)",Font.BOLD,22));
        dpd.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        p2.add(dpd);
        
        cp = new JButton("Cheak Package" );
        cp.setBounds(05,180,300,45);
        cp.setBackground(new Color(37, 80, 192));
        cp.setForeground(Color.white);
        cp.setFont(new Font("Calibri (Body)",Font.BOLD,22));
        cp.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        p2.add(cp);
        
        bp = new JButton("Book Package" );
        bp.setBounds(05,225,300,45);
        bp.setBackground(new Color(37, 80, 192));
        bp.setForeground(Color.white);
        bp.setFont(new Font("Calibri (Body)",Font.BOLD,22));
        bp.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        p2.add(bp);
        
        vp = new JButton("View Package" );
        vp.setBounds(05,270,300,45);
        vp.setBackground(new Color(37, 80, 192));
        vp.setForeground(Color.white);
        vp.setFont(new Font("Calibri (Body)",Font.BOLD,22));
        vp.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        p2.add(vp);
        
        vh = new JButton("View Hotels" );
        vh.setBounds(05,315,300,45);
        vh.setBackground(new Color(37, 80, 192));
        vh.setForeground(Color.white);
        vh.setFont(new Font("Calibri (Body)",Font.BOLD,22));
        vh.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        p2.add(vh);
        
        bh = new JButton("Book Hotel" );
        bh.setBounds(05,360,300,45);
        bh.setBackground(new Color(37, 80, 192));
        bh.setForeground(Color.white);
        bh.setFont(new Font("Calibri (Body)",Font.BOLD,22));
        bh.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        p2.add(bh);
        
        vbh = new JButton("View Booked Hotel" );
        vbh.setBounds(05,405,300,45);
        vbh.setBackground(new Color(37, 80, 192));
        vbh.setForeground(Color.white);
        vbh.setFont(new Font("Calibri (Body)",Font.BOLD,22));
        vbh.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        p2.add(vbh);
        
        de = new JButton("Destinations" );
        de.setBounds(05,450,300,45);
        de.setBackground(new Color(37, 80, 192));
        de.setForeground(Color.white);
        de.setFont(new Font("Calibri (Body)",Font.BOLD,22));
        de.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        p2.add(de);
        
        
        pay = new JButton("Payments" );
        pay.setBounds(05,495,300,45);
        pay.setBackground(new Color(37, 80, 192));
        pay.setForeground(Color.white);
        pay.setFont(new Font("Calibri (Body)",Font.BOLD,25));
        pay.setMargin(new Insets(0,0,0,0));
        pay.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        p2.add(pay);
       
        
        cal = new JButton("Calculator" );
        cal.setBounds(05,540,300,45);
        cal.setBackground(new Color(37, 80, 192));
        cal.setForeground(Color.white);
        cal.setFont(new Font("Calibri (Body)",Font.BOLD,25));
        cal.setMargin(new Insets(0,0,0,0));
        cal.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        p2.add(cal);
                
        note = new JButton("Notepad" );
        note.setBounds(05,585,300,45);
        note.setBackground(new Color(37, 80, 192));
        note.setForeground(Color.white);
        note.setFont(new Font("Calibri (Body)",Font.BOLD,25));
        note.setMargin(new Insets(0,0,0,0));
        note.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        p2.add(note);
        
        about = new JButton("About" );
        about.setBounds(05,632,300,45);
        about.setBackground(new Color(37, 80, 192));
        about.setForeground(Color.white);
        about.setFont(new Font("Calibri (Body)",Font.BOLD,25));
        about.setMargin(new Insets(0,0,0,0));
        about.setBorder(BorderFactory.createLineBorder(Color.black, 2));
        p2.add(about);
   
        i3 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        I2 = i3.getImage().getScaledInstance(1200, 680,  Image.SCALE_DEFAULT);
        i4 = new ImageIcon(I2);
        img2 = new JLabel(i4);
        img2.setBounds(320,65,1200,700);
        add(img2);
        
        text =new JLabel("Travel and Tourism Management System");
        text.setBounds(180,60,900,60);
        text.setForeground(new Color(0,0,0));
        text.setFont(new Font ("Aptos Black",Font.BOLD,45));
        img2.add(text);
             
JLabel usernameLabel = new JLabel("Hello, "+username);
usernameLabel.setFont(new Font("Edwardian Script ITC", Font.BOLD,30)); 
        usernameLabel.setBounds(960,610,250,100);
        usernameLabel.setForeground( Color.YELLOW);
 img2.add(usernameLabel);  // assuming p1 is a JPanel
        setVisible(true);
    }
            
    @Override
    public void actionPerformed(ActionEvent ae) 
    {
        if (ae.getSource() == ad)
        {
            addPersonalDetails addPersonalDetails = new addPersonalDetails(username);
        }
        else if (ae.getSource() == ud)
        {
            updatepersonaldetails updatepersonaldetails = new updatepersonaldetails(username);
        }
        else if (ae.getSource() == vd)
        {
            setVisible(false);
            viewdetails viewdetails = new viewdetails(username);
        }
    }
    public static void main(String[] args) {
        dashBoard d = new dashBoard("");
    }
    
}
