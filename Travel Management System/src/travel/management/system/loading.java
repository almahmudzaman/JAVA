/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;  

public class loading extends JFrame implements Runnable{
    
    Thread t;
    JLabel text,use, loading;
    JProgressBar bar;
    String username;
    public loading(String username)
    {
        this.username=username;
                t = new Thread(this);

        setBounds(500,200,650,400);
        getContentPane().setBackground( Color.white);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        text =new JLabel("Travel and Tourism Application");
        text.setBounds(70, 90, 600, 40);
        text.setForeground(Color.BLUE);
        text.setFont(new Font ("Raleway",Font.BOLD, 34));
        add(text);
        
        bar = new JProgressBar();
        bar.setBounds(120, 160, 400, 30);
            bar.setBackground( Color.orange);
        bar.setForeground(new Color(255, 120, 0));
        bar.setStringPainted(true);
        add(bar);
        
        loading =new JLabel("Loading, please wait...");
        loading.setBounds(230, 200, 250, 30);
        loading.setForeground(Color.RED);
        loading.setFont(new Font ("Raleway",Font.BOLD, 17));
        add(loading);
        
        use =new JLabel("Welcome "+username);
        use.setBounds(20, 310, 400, 40);
        use.setForeground(Color.RED);
        use.setFont(new Font ("Raleway",Font.BOLD, 17));
        add(use);
        
        t.start();
        setVisible(true);
    }
    
    public void run()
    {
        try
        {
            for (int i=1; i<=100; i++)
            {
                int max = bar.getMaximum();
                int value = bar.getValue();
            
                if (value<max)
                {
                    bar.setValue(bar.getValue() + 1);

                }
                else
                {
                    setVisible(false);
                }
              Thread.sleep(50);
            }
                    setVisible(false);
                    dashBoard d = new dashBoard(username);
            
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    /*public static void main(String[] args) {
        new loading("");
    }*/
}

