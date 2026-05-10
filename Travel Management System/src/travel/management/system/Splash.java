package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame implements Runnable
{
    Thread thread;
    Splash()
    {
         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        ImageIcon img1 = new ImageIcon(ClassLoader.getSystemResource("icons/splash.jpg"));
        Image img2 = img1.getImage().getScaledInstance(1280, 600,  Image.SCALE_DEFAULT);
        ImageIcon img3 = new ImageIcon(img2);
        JLabel splash_image = new JLabel(img3);
        add(splash_image);
        
        setVisible(true);
        
        thread = new Thread(this);
        thread.start(); 
    }
    
    @Override
    public void run() 
    {
         try
        {
                Thread.sleep(6000);
                setVisible(false);
                LogIn loginFrame = new LogIn();
                loginFrame.setVisible(true);
        }
        catch(InterruptedException e){}
    }
    
    public static void main(String[] args) 
    {
        Splash frame = new Splash();
        
        int s=1;
        for(int i=1; i<=600; s+=7, i+=6)
        {
            frame.setLocation(770-(s+i)/2, 400 -(i/2));
            frame.setSize(s+i, i);
            
            try
            {
                Thread.sleep(10);
            }
            catch(Exception e){}
        }
    }

}
